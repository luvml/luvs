package luvs;

/** Part of {@link V}, which inherits these: CSS keywords for text and font properties, under their CSS names in upper case with _ for - (SPACE_BETWEEN, TABULAR_NUMS). Use them as V's: import static luvs.V.*. */
public abstract class VKeywordsText extends VKeywordsLayout {
    VKeywordsText() {}

    // all-properties
    public static final String
        REVERT_LAYER = "revert-layer";

    // text-align
    public static final String
        MATCH_PARENT = "match-parent";

    // text-transform
    public static final String
        FULL_WIDTH = "full-width";

    // text-decoration-line
    public static final String
        BLINK = "blink";

    // text-decoration-style
    public static final String
        WAVY = "wavy";

    // text-wrap
    public static final String
        BALANCE = "balance",
        PRETTY = "pretty",
        STABLE = "stable";

    // white-space
    public static final String
        BREAK_SPACES = "break-spaces";

    // font-stretch
    public static final String
        CONDENSED = "condensed",
        EXPANDED = "expanded",
        SEMI_CONDENSED = "semi-condensed",
        SEMI_EXPANDED = "semi-expanded",
        EXTRA_CONDENSED = "extra-condensed",
        EXTRA_EXPANDED = "extra-expanded",
        ULTRA_CONDENSED = "ultra-condensed",
        ULTRA_EXPANDED = "ultra-expanded";

    // font-family
    public static final String
        SERIF = "serif",
        SANS_SERIF = "sans-serif",
        MONOSPACE = "monospace",
        CURSIVE = "cursive",
        FANTASY = "fantasy",
        SYSTEM_UI = "system-ui",
        UI_SERIF = "ui-serif",
        UI_SANS_SERIF = "ui-sans-serif",
        UI_MONOSPACE = "ui-monospace",
        UI_ROUNDED = "ui-rounded",
        MATH = "math",
        EMOJI = "emoji",
        FANGSONG = "fangsong";

    // font-variant
    public static final String
        SMALL_CAPS = "small-caps",
        ALL_SMALL_CAPS = "all-small-caps",
        PETITE_CAPS = "petite-caps",
        ALL_PETITE_CAPS = "all-petite-caps",
        UNICASE = "unicase",
        TITLING_CAPS = "titling-caps";

    // font-variant-numeric
    public static final String
        LINING_NUMS = "lining-nums",
        OLDSTYLE_NUMS = "oldstyle-nums",
        PROPORTIONAL_NUMS = "proportional-nums",
        TABULAR_NUMS = "tabular-nums",
        DIAGONAL_FRACTIONS = "diagonal-fractions",
        STACKED_FRACTIONS = "stacked-fractions",
        ORDINAL = "ordinal",
        SLASHED_ZERO = "slashed-zero";

    // font-size
    public static final String
        XX_SMALL = "xx-small",
        X_SMALL = "x-small",
        SMALL = "small",
        MEDIUM = "medium",
        LARGE = "large",
        X_LARGE = "x-large",
        XX_LARGE = "xx-large",
        XXX_LARGE = "xxx-large",
        SMALLER = "smaller",
        LARGER = "larger";

    // list-style-type
    public static final String
        DECIMAL_LEADING_ZERO = "decimal-leading-zero",
        LOWER_ALPHA = "lower-alpha",
        UPPER_ALPHA = "upper-alpha",
        LOWER_ROMAN = "lower-roman",
        UPPER_ROMAN = "upper-roman",
        LOWER_LATIN = "lower-latin",
        UPPER_LATIN = "upper-latin",
        LOWER_GREEK = "lower-greek";

    // writing-mode
    public static final String
        HORIZONTAL_TB = "horizontal-tb",
        VERTICAL_RL = "vertical-rl",
        VERTICAL_LR = "vertical-lr",
        SIDEWAYS_RL = "sideways-rl",
        SIDEWAYS_LR = "sideways-lr";

    // unicode-bidi
    public static final String
        EMBED = "embed",
        BIDI_OVERRIDE = "bidi-override",
        ISOLATE_OVERRIDE = "isolate-override",
        PLAINTEXT = "plaintext";

    // content
    public static final String
        OPEN_QUOTE = "open-quote",
        CLOSE_QUOTE = "close-quote",
        NO_OPEN_QUOTE = "no-open-quote",
        NO_CLOSE_QUOTE = "no-close-quote";

    // text-rendering
    public static final String
        OPTIMIZESPEED = "optimizespeed",
        OPTIMIZELEGIBILITY = "optimizelegibility",
        GEOMETRICPRECISION = "geometricprecision";

    // text-orientation
    public static final String
        MIXED = "mixed",
        UPRIGHT = "upright",
        SIDEWAYS = "sideways";

    // color
    public static final String
        CURRENTCOLOR = "currentcolor";
}
