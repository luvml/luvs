package luvs;

import static luvs.CssText.*;


/**
 * Part of {@link P}, which inherits these: properties whose value has several parts take them as arguments,
 * gap(px(8), px(16)), transform(translateY(px(1)), scale(0.98)), grid_template_columns(px(200), fr(1)).
 * box_shadow, text_shadow and animation take several whole values too: box_shadow(shadow(..), shadow(..)) is comma separated.
 * Use them as P's: import static luvs.P.*.
 */
public abstract class PShorthands extends PNumbers {
    PShorthands() {}

    static CssPropertyFrag spacedProp(String name, CharSequence... parts) { return new CssProperty(name, spaced(parts)); }

    public static CssPropertyFrag gap(CharSequence... rowAndColumn) { return spacedProp("gap", rowAndColumn); }
    public static CssPropertyFrag outline(CharSequence... widthStyleColor) { return spacedProp("outline", widthStyleColor); }
    public static CssPropertyFrag flex(CharSequence... growShrinkBasis) { return spacedProp("flex", growShrinkBasis); }
    public static CssPropertyFrag flex_flow(CharSequence... directionAndWrap) { return spacedProp("flex-flow", directionAndWrap); }
    public static CssPropertyFrag grid_template_columns(CharSequence... tracks) { return spacedProp("grid-template-columns", tracks); }
    public static CssPropertyFrag grid_template_rows(CharSequence... tracks) { return spacedProp("grid-template-rows", tracks); }
    public static CssPropertyFrag grid_auto_flow(CharSequence... parts) { return spacedProp("grid-auto-flow", parts); }
    public static CssPropertyFrag place_items(CharSequence... alignAndJustify) { return spacedProp("place-items", alignAndJustify); }
    public static CssPropertyFrag place_content(CharSequence... alignAndJustify) { return spacedProp("place-content", alignAndJustify); }
    public static CssPropertyFrag place_self(CharSequence... alignAndJustify) { return spacedProp("place-self", alignAndJustify); }
    public static CssPropertyFrag overflow(CharSequence... xAndY) { return spacedProp("overflow", xAndY); }
    public static CssPropertyFrag transform(CharSequence... functions) { return spacedProp("transform", functions); }
    public static CssPropertyFrag filter(CharSequence... functions) { return spacedProp("filter", functions); }
    public static CssPropertyFrag backdrop_filter(CharSequence... functions) { return spacedProp("backdrop-filter", functions); }
    public static CssPropertyFrag text_decoration(CharSequence... lineStyleColor) { return spacedProp("text-decoration", lineStyleColor); }
    public static CssPropertyFrag text_decoration_line(CharSequence... lines) { return spacedProp("text-decoration-line", lines); }
    public static CssPropertyFrag list_style(CharSequence... parts) { return spacedProp("list-style", parts); }
    public static CssPropertyFrag columns(CharSequence... widthAndCount) { return spacedProp("columns", widthAndCount); }
    public static CssPropertyFrag border_spacing(CharSequence... horizontalAndVertical) { return spacedProp("border-spacing", horizontalAndVertical); }
    public static CssPropertyFrag border_color(CharSequence... sides) { return spacedProp("border-color", sides); }
    public static CssPropertyFrag border_style(CharSequence... sides) { return spacedProp("border-style", sides); }
    public static CssPropertyFrag background_position(CharSequence... xAndY) { return spacedProp("background-position", xAndY); }
    public static CssPropertyFrag background_size(CharSequence... widthAndHeight) { return spacedProp("background-size", widthAndHeight); }
    public static CssPropertyFrag object_position(CharSequence... xAndY) { return spacedProp("object-position", xAndY); }
    public static CssPropertyFrag transform_origin(CharSequence... xYZ) { return spacedProp("transform-origin", xYZ); }
    public static CssPropertyFrag font(CharSequence... parts) { return spacedProp("font", parts); }
    public static CssPropertyFrag font_variant_numeric(CharSequence... values) { return spacedProp("font-variant-numeric", values); }
    public static CssPropertyFrag container_type(CharSequence... values) { return spacedProp("container-type", values); }
    public static CssPropertyFrag transition_property(CharSequence... properties) { return new CssProperty("transition-property", commas(properties)); }

    public static CssPropertyFrag box_shadow(CharSequence... partsOrShadows) { return new CssProperty("box-shadow", layers(partsOrShadows)); }
    public static CssPropertyFrag text_shadow(CharSequence... partsOrShadows) { return new CssProperty("text-shadow", layers(partsOrShadows)); }
    public static CssPropertyFrag animation(CharSequence... partsOrAnimations) { return new CssProperty("animation", layers(partsOrAnimations)); }

    /** grid_template_areas("header header", "sidebar main"): each row is quoted. */
    public static CssPropertyFrag grid_template_areas(CharSequence... rows) {
        var quoted = new String[rows.length];
        for (var i = 0; i < rows.length; i++) {
            var r = str(rows[i]);
            quoted[i] = r.startsWith("\"") ? r : "\"" + r + "\"";
        }
        return new CssProperty("grid-template-areas", String.join(" ", quoted));
    }

    public static String grid_repeat(int count, CharSequence... tracks) { return V.repeat(count, tracks); }
}
