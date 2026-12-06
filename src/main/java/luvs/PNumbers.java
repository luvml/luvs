package luvs;

import static luvs.CssText.*;

/**
 * Part of {@link P}, which inherits these: properties that take a plain number, flex(1), flex_shrink(0), grid_column(1, 3),
 * important(9999), and 0 for a length: margin(0), top(0), inset(0). Any other number for a length throws, naming px(..).
 * Use them as P's: import static luvs.P.*.
 */
public abstract class PNumbers extends PText {
    PNumbers() {}

    static CssPropertyFrag num(String name, Number value) { return new CssProperty(name, number(value)); }
    static CssPropertyFrag zero(String name, Number value) { return new CssProperty(name, zeroLength(name.replace('-', '_'), value)); }

    public static String important(Number value) { return number(value) + " !important"; }

    public static CssPropertyFrag flex(Number grow) { return num("flex", grow); }
    public static CssPropertyFrag flex(Number grow, Number shrink) { return new CssProperty("flex", number(grow) + " " + number(shrink)); }
    public static CssPropertyFrag flex(Number grow, Number shrink, CharSequence basis) { return new CssProperty("flex", number(grow) + " " + number(shrink) + " " + str(basis)); }
    public static CssPropertyFrag flex(Number grow, Number shrink, Number basis) { return new CssProperty("flex", number(grow) + " " + number(shrink) + " " + number(basis)); }
    public static CssPropertyFrag flex_grow(Number value) { return num("flex-grow", value); }
    public static CssPropertyFrag flex_shrink(Number value) { return num("flex-shrink", value); }
    public static CssPropertyFrag grid_column(Number line) { return num("grid-column", line); }
    public static CssPropertyFrag grid_column(Number start, Number end) { return new CssProperty("grid-column", number(start) + " / " + number(end)); }
    public static CssPropertyFrag grid_row(Number line) { return num("grid-row", line); }
    public static CssPropertyFrag grid_row(Number start, Number end) { return new CssProperty("grid-row", number(start) + " / " + number(end)); }
    public static CssPropertyFrag column_count(Number value) { return num("column-count", value); }
    public static CssPropertyFrag orphans(Number value) { return num("orphans", value); }
    public static CssPropertyFrag widows(Number value) { return num("widows", value); }
    public static CssPropertyFrag tab_size(Number value) { return num("tab-size", value); }
    public static CssPropertyFrag animation_iteration_count(Number value) { return num("animation-iteration-count", value); }
    public static CssPropertyFrag aspect_ratio(Number value) { return num("aspect-ratio", value); }
    public static CssPropertyFrag fill_opacity(Number value) { return num("fill-opacity", value); }
    public static CssPropertyFrag stroke_opacity(Number value) { return num("stroke-opacity", value); }
    public static CssPropertyFrag stroke_width(Number value) { return num("stroke-width", value); }
    public static CssPropertyFrag stroke_miterlimit(Number value) { return num("stroke-miterlimit", value); }
    public static CssPropertyFrag zoom(Number value) { return num("zoom", value); }
    public static CssPropertyFrag line_clamp(Number lines) { return num("line-clamp", lines); }
    public static CssPropertyFrag webkit_line_clamp(Number lines) { return num("-webkit-line-clamp", lines); }
    public static CssPropertyFrag font_size_adjust(Number value) { return num("font-size-adjust", value); }

    public static CssPropertyFrag margin(Number zero) { return zero("margin", zero); }
    /** margin(0, AUTO) is margin: 0 auto. */
    public static CssPropertyFrag margin(Number zero, CharSequence... rest) { return new CssProperty("margin", zeroLength("margin", zero) + " " + spaced(rest)); }
    public static CssPropertyFrag padding(Number zero, CharSequence... rest) { return new CssProperty("padding", zeroLength("padding", zero) + " " + spaced(rest)); }
    public static CssPropertyFrag margin_top(Number zero) { return zero("margin-top", zero); }
    public static CssPropertyFrag margin_right(Number zero) { return zero("margin-right", zero); }
    public static CssPropertyFrag margin_bottom(Number zero) { return zero("margin-bottom", zero); }
    public static CssPropertyFrag margin_left(Number zero) { return zero("margin-left", zero); }
    public static CssPropertyFrag padding(Number zero) { return zero("padding", zero); }
    public static CssPropertyFrag padding_top(Number zero) { return zero("padding-top", zero); }
    public static CssPropertyFrag padding_right(Number zero) { return zero("padding-right", zero); }
    public static CssPropertyFrag padding_bottom(Number zero) { return zero("padding-bottom", zero); }
    public static CssPropertyFrag padding_left(Number zero) { return zero("padding-left", zero); }
    public static CssPropertyFrag top(Number zero) { return zero("top", zero); }
    public static CssPropertyFrag right(Number zero) { return zero("right", zero); }
    public static CssPropertyFrag bottom(Number zero) { return zero("bottom", zero); }
    public static CssPropertyFrag left(Number zero) { return zero("left", zero); }
    public static CssPropertyFrag inset(Number zero) { return zero("inset", zero); }
    public static CssPropertyFrag gap(Number zero) { return zero("gap", zero); }
    public static CssPropertyFrag row_gap(Number zero) { return zero("row-gap", zero); }
    public static CssPropertyFrag column_gap(Number zero) { return zero("column-gap", zero); }
    public static CssPropertyFrag border(Number zero) { return zero("border", zero); }
    public static CssPropertyFrag border_radius(Number zero) { return zero("border-radius", zero); }
    public static CssPropertyFrag outline(Number zero) { return zero("outline", zero); }
    public static CssPropertyFrag letter_spacing(Number zero) { return zero("letter-spacing", zero); }
}
