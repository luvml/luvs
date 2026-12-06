package luvs;

import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/** Turning values into CSS text, shared by P, V and their parts. */
final class CssText {
    private CssText() {}

    static String str(CharSequence value) {
        luvx.NameOnlyCharSeq.requireText(value, "CSS value");
        if (value instanceof Keyframes k) return k.getName();
        return value instanceof luvx.DelegatedCharSeq d ? d.delegatedCharSeqVal() : value.toString();
    }

    static String spaced(CharSequence... values) {
        return Stream.of(values).map(CssText::str).collect(Collectors.joining(" "));
    }

    static String commas(CharSequence... values) {
        return Stream.of(values).map(CssText::str).collect(Collectors.joining(", "));
    }

    /** One value per argument (comma separated) when every argument is a whole value such as "0 1px 3px red", else the parts of one value. */
    static String layers(CharSequence... values) {
        var texts = Stream.of(values).map(CssText::str).toList();
        var whole = texts.size() > 1 && texts.stream().allMatch(CssText::hasTopLevelSpace);
        return String.join(whole ? ", " : " ", texts);
    }

    static boolean hasTopLevelSpace(String s) {
        var depth = 0;
        for (var c : s.trim().toCharArray()) {
            if (c == '(') depth++;
            else if (c == ')') depth--;
            else if (Character.isWhitespace(c) && depth == 0) return true;
        }
        return false;
    }

    /**
     * transition(BACKGROUND_COLOR, s(0.2), EASE, TRANSFORM, s(0.2), EASE) is "background-color 0.2s ease, transform 0.2s ease":
     * a new transition starts at each property that follows a duration or timing function, and a whole one ("opacity 0.2s") stands alone.
     */
    static String transitions(CharSequence... parts) {
        var groups = new java.util.ArrayList<java.util.List<String>>();
        var timed = false;
        for (var p : parts) {
            var s = str(p);
            var whole = hasTopLevelSpace(s);
            var timing = isTiming(p, s);
            if (groups.isEmpty() || whole || (!timing && timed)) { groups.add(new java.util.ArrayList<>()); timed = false; }
            groups.getLast().add(s);
            timed = timed || timing || whole;
        }
        return groups.stream().map(g -> String.join(" ", g)).collect(Collectors.joining(", "));
    }

    static final Set<String> TIMING_KEYWORDS = Set.of("ease", "linear", "ease-in", "ease-out", "ease-in-out", "step-start", "step-end", "allow-discrete");

    static boolean isTiming(CharSequence p, String s) {
        return p instanceof luvs.values.Time || p instanceof luvs.values.TimingFunction || isDuration(s)
            || TIMING_KEYWORDS.contains(s) || s.startsWith("cubic-bezier(") || s.startsWith("steps(") || s.startsWith("linear(");
    }

    /** "0.2s", "200ms", "-1s": a number then s or ms (no regex, which would weigh on a TeaVM bundle). */
    static boolean isDuration(String s) {
        var end = s.endsWith("ms") ? s.length() - 2 : s.endsWith("s") ? s.length() - 1 : -1;
        if (end <= 0) return false;
        var digits = 0;
        for (var i = 0; i < end; i++) {
            var c = s.charAt(i);
            if (Character.isDigit(c)) digits++;
            else if (!(c == '.' || (c == '-' && i == 0))) return false;
        }
        return digits > 0;
    }

    static boolean isHexDigits(String s) {
        if (s.length() != 3 && s.length() != 4 && s.length() != 6 && s.length() != 8) return false;
        for (var c : s.toCharArray()) if (Character.digit(c, 16) < 0) return false;
        return true;
    }

    static String number(Number n) {
        var d = n.doubleValue();
        return d == Math.rint(d) && !Double.isInfinite(d) && Math.abs(d) < 1e15 ? Long.toString((long) d) : n.toString();
    }

    /** A length given as a plain number: 0 is "0", anything else needs a unit. */
    static String zeroLength(String property, Number n) {
        if (n.doubleValue() == 0) return "0";
        throw new IllegalArgumentException(property + "(" + n + "): a length needs a unit, write px(" + n + "), rem(" + n + ") or percent(" + n + ")");
    }

    static final Set<String> CONTENT_KEYWORDS = Set.of("none", "normal", "open-quote", "close-quote", "no-open-quote", "no-close-quote",
        "inherit", "initial", "unset", "revert", "revert-layer");

    /** content: text is a CSS string, so plain text is quoted; keywords, functions and already quoted text stay as they are. */
    static String contentValue(CharSequence value) {
        var s = str(value);
        if (s.isEmpty()) return "\"\"";
        if (s.contains("\"") || s.contains("'") || s.contains("(") || CONTENT_KEYWORDS.contains(s.trim().toLowerCase())) return s;
        return "\"" + s + "\"";
    }
}
