package luvs;


/** Turning values into CSS text, shared by P, V and their parts. */
final class CssText {
    private CssText() {}

    static String str(CharSequence value) {
        luvx.NameOnlyCharSeq.requireText(value, "CSS value");
        if (value instanceof Keyframes k) return k.getName();
        return value instanceof luvx.DelegatedCharSeq d ? d.delegatedCharSeqVal() : value.toString();
    }

    /*
     * Plain loops instead of Collectors, String.format and split: under TeaVM 0.17, Collectors reaches Class.getEnumConstants
     * (an EnumSet), whose array creation crashes the build when nothing reaches Array.newInstance; String.format adds about
     * 200 KB (java.util.Formatter) and split the regex engine.
     */
    static String spaced(CharSequence... values) {
        return joinTexts(" ", values);
    }

    static String commas(CharSequence... values) {
        return joinTexts(", ", values);
    }

    static String joinTexts(String separator, CharSequence... values) {
        var b = new StringBuilder();
        for (var i = 0; i < values.length; i++) b.append(i > 0 ? separator : "").append(str(values[i]));
        return b.toString();
    }

    /** Each item's toString(), joined. */
    static String join(String separator, Iterable<?> items) {
        var b = new StringBuilder();
        for (var item : items) b.append(b.length() > 0 ? separator : "").append(item);
        return b.toString();
    }

    static String join(String separator, Object[] items) {
        var b = new StringBuilder();
        for (var i = 0; i < items.length; i++) b.append(i > 0 ? separator : "").append(items[i]);
        return b.toString();
    }

    /** Appends each line of the text indented by four spaces, as text.split("\n") gives them (trailing empty lines dropped). */
    static void indentLines(StringBuilder out, String text) {
        var lines = new java.util.ArrayList<String>();
        var from = 0;
        for (var i = text.indexOf('\n'); i >= 0; i = text.indexOf('\n', from)) {
            lines.add(text.substring(from, i));
            from = i + 1;
        }
        lines.add(text.substring(from));
        if (!text.isEmpty()) while (!lines.isEmpty() && lines.get(lines.size() - 1).isEmpty()) lines.remove(lines.size() - 1);
        for (var line : lines) out.append("    ").append(line).append('\n');
    }

    /** One value per argument (comma separated) when every argument is a whole value such as "0 1px 3px red", else the parts of one value. */
    static String layers(CharSequence... values) {
        var texts = new String[values.length];
        var whole = values.length > 1;
        for (var i = 0; i < values.length; i++) {
            texts[i] = str(values[i]);
            whole = whole && hasTopLevelSpace(texts[i]);
        }
        return String.join(whole ? ", " : " ", texts);
    }

    static boolean hasTopLevelSpace(String s) {
        var depth = 0;
        for (var c : s.trim().toCharArray()) {
            if (c == '(') depth++;
            else if (c == ')') depth--;
            else if ((c == ' ' || c == '\t' || c == '\n' || c == '\r' || c == '\f') && depth == 0) return true;
        }
        return false;
    }

    /**
     * transition(BACKGROUND_COLOR, s(0.2), EASE, TRANSFORM, s(0.2), EASE) is "background-color 0.2s ease, transform 0.2s ease":
     * a new transition starts at each property that follows a duration or timing function, and a whole one ("opacity 0.2s") stands alone.
     */
    static String transitions(CharSequence... parts) {
        var b = new StringBuilder();
        var timed = false;
        for (var p : parts) {
            var s = str(p);
            var whole = hasTopLevelSpace(s);
            var timing = isTiming(p, s);
            if (b.length() > 0) b.append(whole || (!timing && timed) ? ", " : " ");
            if (whole || (!timing && timed)) timed = false;
            b.append(s);
            timed = timed || timing || whole;
        }
        return b.toString();
    }

    static boolean isTiming(CharSequence p, String s) {
        return p instanceof luvs.values.Time || p instanceof luvs.values.TimingFunction || isDuration(s) || isTimingKeyword(s)
            || s.startsWith("cubic-bezier(") || s.startsWith("steps(") || s.startsWith("linear(");
    }

    static boolean isTimingKeyword(String s) {
        return switch (s) {
            case "ease", "linear", "ease-in", "ease-out", "ease-in-out", "step-start", "step-end", "allow-discrete" -> true;
            default -> false;
        };
    }

    /** "0.2s", "200ms", "-1s": a number then s or ms (no regex, which would weigh on a TeaVM bundle). */
    static boolean isDuration(String s) {
        var end = s.endsWith("ms") ? s.length() - 2 : s.endsWith("s") ? s.length() - 1 : -1;
        if (end <= 0) return false;
        var digits = 0;
        for (var i = 0; i < end; i++) {
            var c = s.charAt(i);
            if (c >= '0' && c <= '9') digits++;
            else if (!(c == '.' || (c == '-' && i == 0))) return false;
        }
        return digits > 0;
    }

    static boolean isHexDigits(String s) {
        if (s.length() != 3 && s.length() != 4 && s.length() != 6 && s.length() != 8) return false;
        for (var c : s.toCharArray()) if (!(c >= '0' && c <= '9' || c >= 'a' && c <= 'f' || c >= 'A' && c <= 'F')) return false;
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

    static boolean isContentKeyword(String s) {
        return switch (s) {
            case "none", "normal", "open-quote", "close-quote", "no-open-quote", "no-close-quote",
                 "inherit", "initial", "unset", "revert", "revert-layer" -> true;
            default -> false;
        };
    }

    /** content: text is a CSS string, so plain text is quoted; keywords, functions and already quoted text stay as they are. */
    static String contentValue(CharSequence value) {
        var s = str(value);
        if (s.isEmpty()) return "\"\"";
        if (s.contains("\"") || s.contains("'") || s.contains("(") || isContentKeyword(s.trim())) return s;
        return "\"" + s + "\"";
    }
}
