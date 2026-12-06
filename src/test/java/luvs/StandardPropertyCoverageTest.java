package luvs;

import static org.junit.jupiter.api.Assertions.*;

import java.io.*;
import java.lang.reflect.*;
import java.nio.charset.StandardCharsets;
import java.util.*;
import org.junit.jupiter.api.Test;

/**
 * Every CSS property of the W3C list (w3c-css-properties.txt) has a P function under the name a model guesses, and every
 * keyword of css-keywords.txt a constant; new names do not collide with luvml's or hide P's inside a CssClass enum.
 */
class StandardPropertyCoverageTest {
    static final Set<String> JAVA_KEYWORDS = Set.of("continue", "float", "default", "static", "final", "import", "package");

    static List<String> lines(String resource) throws IOException {
        try (var in = new BufferedReader(new InputStreamReader(StandardPropertyCoverageTest.class.getResourceAsStream("/" + resource), StandardCharsets.UTF_8))) {
            return in.lines().map(String::trim).filter(l -> !l.isEmpty() && !l.startsWith("#")).toList();
        }
    }

    /** The property's name in snake_case; _ after a Java keyword, and rotate_ because rotate(..) is the transform function. */
    static String guess(String property) {
        var name = property.replaceFirst("^-", "").replace('-', '_');
        return JAVA_KEYWORDS.contains(name) || name.equals("rotate") ? name + "_" : name;
    }

    static String render(String function, String value) throws Exception {
        try {
            return P.class.getMethod(function, CharSequence.class).invoke(null, value).toString();
        } catch (NoSuchMethodException e) {
            return P.class.getMethod(function, CharSequence[].class).invoke(null, (Object) new CharSequence[]{value}).toString();
        }
    }

    @Test
    void everyStandardPropertyHasAFunction() throws Exception {
        var missing = new ArrayList<String>();
        var wrong = new ArrayList<String>();
        var properties = lines("w3c-css-properties.txt");
        for (var property : properties) {
            try {
                var css = render(guess(property), "inherit");
                if (!css.equals(property + ": inherit;")) wrong.add(guess(property) + " writes " + css);
            } catch (NoSuchMethodException e) {
                missing.add(property + " -> " + guess(property) + "(CharSequence)");
            }
        }
        assertTrue(properties.size() > 650, "the list was read");
        assertEquals(List.of(), missing, "properties without a P function");
        assertEquals(List.of(), wrong, "functions writing another property");
    }

    @Test
    void everyCommonKeywordHasAConstant() throws Exception {
        var missing = new ArrayList<String>();
        for (var line : lines("css-keywords.txt"))
            for (var keyword : line.substring(line.indexOf(':') + 1).trim().split("\\s+")) {
                var name = keyword.toUpperCase().replace('-', '_');
                var text = constant(V.class, name);
                if (text == null) text = constant(MQ.class, name);
                if (text == null || !text.equalsIgnoreCase(keyword)) missing.add(keyword + " -> " + name + (text == null ? "" : " is " + text));
            }
        assertEquals(List.of(), missing, "keywords without a constant of that text");
    }

    static String constant(Class<?> type, String name) throws Exception {
        try {
            var value = type.getField(name).get(null);
            return value instanceof luvx.DelegatedCharSeq d ? d.delegatedCharSeqVal() : value.toString();
        } catch (NoSuchFieldException e) {
            return null;
        }
    }

    static Set<String> statics(Class<?>... types) {
        var names = new TreeSet<String>();
        for (var t : types) for (var m : t.getMethods()) if (Modifier.isStatic(m.getModifiers())) names.add(m.getName());
        return names;
    }

    static final Class<?>[] LUVS = {P.class, V.class, MQ.class, CssRules.class, Selector.class, Keyframes.class, CssComment.class, CssEmptyLine.class};
    static final Class<?>[] LUVML = {luvml.A.class, luvml.E.class, luvml.Frags.class};

    @Test
    void namesSharedWithLuvmlAreTheKnownOnes() {
        var shared = statics(LUVS);
        shared.retainAll(statics(LUVML));
        // width_, height_, content_, size_, translate_ exist for these; em, s, max, min, var, media, span take other argument types
        assertEquals(new TreeSet<>(List.of("content", "em", "height", "max", "media", "min", "s", "size", "span", "translate", "var", "width")), shared);
    }

    @Test
    void cssClassMethodsHideOnlyTheKnownNames() {
        var methods = new TreeSet<String>();
        for (var m : CssClass.class.getMethods()) if (!Modifier.isStatic(m.getModifiers())) methods.add(m.getName());
        var hidesLuvs = new TreeSet<>(methods);
        hidesLuvs.retainAll(statics(LUVS));
        var hidesLuvml = new TreeSet<>(methods);
        hidesLuvml.retainAll(statics(LUVML));
        assertEquals(new TreeSet<>(List.of("and", "highlight", "not")), hidesLuvs, "inside a CssClass enum these mean the class's own");
        assertEquals(new TreeSet<>(List.of("checked", "disabled", "empty", "name", "placeholder", "required")), hidesLuvml, "luvml has a _ form for each");
    }

    @Test
    void importedConstantsAreNotAmbiguous() {
        var owners = new TreeMap<String, Set<Class<?>>>();
        for (var t : List.of(V.class, MQ.class, CssProp.class, HtmlTag.class))
            for (var f : t.getFields()) if (Modifier.isStatic(f.getModifiers())) owners.computeIfAbsent(f.getName(), k -> new HashSet<>()).add(f.getDeclaringClass());
        var twice = owners.entrySet().stream().filter(e -> e.getValue().size() > 1).map(Map.Entry::getKey).toList();
        assertEquals(List.of(), twice, "a name declared by two of V, MQ, CssProp, HtmlTag is ambiguous when all are imported");
    }
}
