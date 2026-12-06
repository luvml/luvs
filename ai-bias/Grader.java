import java.net.URI;
import java.net.URLClassLoader;
import java.nio.file.*;
import java.util.*;
import java.util.regex.*;
import java.util.stream.*;
import javax.tools.*;

/**
 * java -cp <luvs + luvml> Grader.java tasks.txt answers.txt [more answers...]
 * Each answer line "NN: <luvs expression>" becomes a method; failing methods are reported with javac's message and dropped,
 * the rest are rendered and compared with the task's CSS, normalised for whitespace, quotes, hex case and zero units.
 * Classes (.card) and custom properties (--main-color) found in the tasks are declared as enums, as a model is told.
 */
public class Grader {
    public static void main(String[] args) throws Exception {
        var tasks = lines(Path.of(args[0]));
        var matrix = new TreeMap<String, StringBuilder>();
        for (var i = 1; i < args.length; i++) {
            var results = grade(tasks, Path.of(args[i]));
            results.forEach((t, r) -> matrix.computeIfAbsent(t, k -> new StringBuilder()).append(r.equals("OK") ? " ." : " " + r.charAt(0)));
        }
        if (args.length > 2) {
            System.out.println("== per task (. right, C compile, W wrong css, T throws, M missing)");
            matrix.forEach((t, s) -> { if (s.toString().replace(" .", "").length() > 0) System.out.println(t + s + "   " + tasks.get(t)); });
        }
    }

    static Map<String, String> lines(Path p) throws Exception {
        var m = new TreeMap<String, String>();
        for (var l : Files.readAllLines(p)) {
            var c = l.indexOf(':');
            if (c > 0 && l.substring(0, c).trim().matches("\\d+")) m.put("%02d".formatted(Integer.parseInt(l.substring(0, c).trim())), l.substring(c + 1).trim());
        }
        return m;
    }

    static Map<String, String> grade(Map<String, String> tasks, Path answersFile) throws Exception {
        var answers = lines(answersFile);
        var failed = new TreeMap<String, String>();
        var compiled = (Class<?>) null;
        for (var round = 0; round < 80 && compiled == null; round++) {
            var src = source(tasks.values(), answers, failed.keySet());
            var diags = new DiagnosticCollector<JavaFileObject>();
            var out = Files.createTempDirectory("grader");
            var file = new SimpleJavaFileObject(URI.create("string:///graded/Answers.java"), JavaFileObject.Kind.SOURCE) {
                @Override public CharSequence getCharContent(boolean b) { return src; }
            };
            var ok = ToolProvider.getSystemJavaCompiler().getTask(null, null, diags, List.of("-d", out.toString(), "-cp", System.getProperty("java.class.path"), "-Xmaxerrs", "1000", "-proc:none"), null, List.of(file)).call();
            if (ok) {
                compiled = new URLClassLoader(new java.net.URL[]{out.toUri().toURL()}, Grader.class.getClassLoader()).loadClass("graded.Answers");
                break;
            }
            var before = failed.size();
            for (var d : diags.getDiagnostics()) {
                if (d.getKind() != Diagnostic.Kind.ERROR) continue;
                var task = taskAtLine(src, (int) d.getLineNumber());
                if (task != null && !failed.containsKey(task)) failed.put(task, "COMPILE: " + d.getMessage(null).lines().map(String::trim)
                    .filter(l -> !l.startsWith("location:")).limit(2).collect(Collectors.joining("  ")));
            }
            if (failed.size() == before) throw new IllegalStateException("harness does not compile: " + diags.getDiagnostics());
        }
        var results = new TreeMap<String, String>();
        for (var t : tasks.keySet()) {
            if (!answers.containsKey(t)) { results.put(t, "MISSING ANSWER"); continue; }
            if (failed.containsKey(t)) { results.put(t, failed.get(t)); continue; }
            try {
                var css = render(compiled.getMethod("t" + t).invoke(null));
                results.put(t, canon(tasks.get(t)).equals(canon(css)) ? "OK" : "WRONG CSS: " + css.replaceAll("\\s+", " "));
            } catch (java.lang.reflect.InvocationTargetException e) {
                results.put(t, "THROWS: " + e.getCause());
            }
        }
        var okCount = results.values().stream().filter("OK"::equals).count();
        System.out.println("== " + answersFile.getFileName() + ": " + okCount + " of " + tasks.size() + " right");
        for (var e : results.entrySet()) if (!e.getValue().equals("OK")) System.out.println(e.getKey() + "  " + answers.getOrDefault(e.getKey(), "") + "\n      -> " + e.getValue());
        return results;
    }

    static final String IMPORTS = String.join("\n",
        "package graded;",
        "import static luvs.P.*;", "import static luvs.V.*;", "import static luvs.HtmlTag.*;", "import static luvs.CssRules.*;",
        "import static luvs.CssProp.*;", "import static luvs.MQ.*;", "import static luvs.Selector.*;", "import static luvs.Keyframes.*;",
        "import static luvs.CssComment.*;", "import static luvs.CssEmptyLine.*;",
        "import luvs.*;", "import luvs.values.*;",
        "import static luvml.E.*;", "import static luvml.A.*;", "import static luvml.Frags.*;", "");

    static String source(Collection<String> tasks, Map<String, String> answers, Set<String> skip) {
        var classes = names(tasks, "\\.([a-zA-Z_][\\w-]*)(?=[^{]*\\{)");
        var vars = names(tasks, "--([a-zA-Z_][\\w-]*)");
        var b = new StringBuilder(IMPORTS);
        classes.forEach(c -> b.append("import static graded.Cls.").append(c).append(";\n"));
        vars.forEach(v -> b.append("import static graded.Theme.").append(v).append(";\n"));
        b.append("enum Cls implements CssClass { ").append(String.join(", ", classes)).append(" }\n");
        b.append("enum Theme implements CssVariable { ").append(String.join(", ", vars)).append(" }\n");
        b.append("public class Answers {\n");
        names(tasks, "@keyframes\\s+([a-zA-Z_][\\w-]*)").forEach(k -> b.append("static final Keyframes ").append(k).append(" = keyframes(\"").append(k.replace('_', '-')).append("\");\n"));
        for (var e : answers.entrySet()) {
            var expr = skip.contains(e.getKey()) ? "null" : e.getValue().replaceAll(";\\s*$", "");
            b.append("// task ").append(e.getKey()).append("\npublic static Object t").append(e.getKey()).append("() { return ").append(expr).append("; }\n");
        }
        return b.append("}\n").toString();
    }

    static Set<String> names(Collection<String> tasks, String regex) {
        var p = Pattern.compile(regex);
        return tasks.stream().flatMap(t -> p.matcher(t).results().map(r -> r.group(1).replace('-', '_'))).collect(Collectors.toCollection(TreeSet::new));
    }

    static String taskAtLine(String src, int line) {
        var ls = src.lines().toList();
        for (var i = Math.min(line, ls.size()) - 1; i >= 0; i--) if (ls.get(i).startsWith("// task ")) return ls.get(i).substring(8).trim();
        return null;
    }

    static String render(Object o) {
        return switch (o) {
            case null -> "null";
            case luvx.DelegatedCharSeq d -> d.delegatedCharSeqVal();
            case Object[] a -> Stream.of(a).map(Grader::render).collect(Collectors.joining("\n"));
            case Collection<?> c -> c.stream().map(Grader::render).collect(Collectors.joining("\n"));
            default -> o.toString();
        };
    }

    /** Same CSS when equal after: comments dropped, ' as ", whitespace collapsed and removed around punctuation, hex lower case and 6 digits (white, black as hex), 0px as 0, .5 as 0.5, 1.0 as 1. */
    static String canon(String css) {
        var s = css.replaceAll("(?s)/\\*.*?\\*/", "").replace('\'', '"').replaceAll("\\s+", " ");
        s = s.replaceAll("\\s*([{};:,>~+()!])\\s*", "$1").replace(";}", "}").replaceAll(";$", "").trim();
        s = s.replaceAll("(?<![\\w-])white(?![\\w-])", "#fff").replaceAll("(?<![\\w-])black(?![\\w-])", "#000");
        s = Pattern.compile("#[0-9a-fA-F]{3,8}\\b").matcher(s).replaceAll(r -> r.group().toLowerCase());
        s = s.replaceAll("#([0-9a-f])([0-9a-f])([0-9a-f])\\b", "#$1$1$2$2$3$3");
        s = s.replaceAll("(?<![\\w.])0(px|rem|em)\\b", "0").replaceAll("(?<![\\w.])\\.(\\d)", "0.$1").replaceAll("(\\d)\\.0+\\b", "$1");
        return s;
    }
}
