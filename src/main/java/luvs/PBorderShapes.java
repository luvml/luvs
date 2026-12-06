package luvs;

/** Part of {@link P}, which inherits these: the CSS properties of Borders and Box Decorations on the W3C list (all-properties.en.json, REC/CR/CRD/WD). Use them as P's: import static luvs.P.*. */
public abstract class PBorderShapes extends PMotion {
    PBorderShapes() {}

    public static CssPropertyFrag border_block_clip(CharSequence value) { return new CssProperty("border-block-clip", value); }
    public static CssPropertyFrag border_block_end_clip(CharSequence value) { return new CssProperty("border-block-end-clip", value); }
    public static CssPropertyFrag border_block_end_radius(CharSequence value) { return new CssProperty("border-block-end-radius", value); }
    public static CssPropertyFrag border_block_start_clip(CharSequence value) { return new CssProperty("border-block-start-clip", value); }
    public static CssPropertyFrag border_block_start_radius(CharSequence value) { return new CssProperty("border-block-start-radius", value); }
    public static CssPropertyFrag border_bottom_clip(CharSequence value) { return new CssProperty("border-bottom-clip", value); }
    public static CssPropertyFrag border_bottom_radius(CharSequence value) { return new CssProperty("border-bottom-radius", value); }
    public static CssPropertyFrag border_clip(CharSequence value) { return new CssProperty("border-clip", value); }
    public static CssPropertyFrag border_end_end_radius(CharSequence value) { return new CssProperty("border-end-end-radius", value); }
    public static CssPropertyFrag border_end_start_radius(CharSequence value) { return new CssProperty("border-end-start-radius", value); }
    public static CssPropertyFrag border_inline_clip(CharSequence value) { return new CssProperty("border-inline-clip", value); }
    public static CssPropertyFrag border_inline_end_clip(CharSequence value) { return new CssProperty("border-inline-end-clip", value); }
    public static CssPropertyFrag border_inline_end_radius(CharSequence value) { return new CssProperty("border-inline-end-radius", value); }
    public static CssPropertyFrag border_inline_start_clip(CharSequence value) { return new CssProperty("border-inline-start-clip", value); }
    public static CssPropertyFrag border_inline_start_radius(CharSequence value) { return new CssProperty("border-inline-start-radius", value); }
    public static CssPropertyFrag border_left_clip(CharSequence value) { return new CssProperty("border-left-clip", value); }
    public static CssPropertyFrag border_left_radius(CharSequence value) { return new CssProperty("border-left-radius", value); }
    public static CssPropertyFrag border_limit(CharSequence value) { return new CssProperty("border-limit", value); }
    public static CssPropertyFrag border_right_clip(CharSequence value) { return new CssProperty("border-right-clip", value); }
    public static CssPropertyFrag border_right_radius(CharSequence value) { return new CssProperty("border-right-radius", value); }
    public static CssPropertyFrag border_shape(CharSequence value) { return new CssProperty("border-shape", value); }
    public static CssPropertyFrag border_start_end_radius(CharSequence value) { return new CssProperty("border-start-end-radius", value); }
    public static CssPropertyFrag border_start_start_radius(CharSequence value) { return new CssProperty("border-start-start-radius", value); }
    public static CssPropertyFrag border_top_clip(CharSequence value) { return new CssProperty("border-top-clip", value); }
    public static CssPropertyFrag border_top_radius(CharSequence value) { return new CssProperty("border-top-radius", value); }
    public static CssPropertyFrag box_shadow_blur(CharSequence value) { return new CssProperty("box-shadow-blur", value); }
    public static CssPropertyFrag box_shadow_color(CharSequence value) { return new CssProperty("box-shadow-color", value); }
    public static CssPropertyFrag box_shadow_offset(CharSequence value) { return new CssProperty("box-shadow-offset", value); }
    public static CssPropertyFrag box_shadow_position(CharSequence value) { return new CssProperty("box-shadow-position", value); }
    public static CssPropertyFrag box_shadow_spread(CharSequence value) { return new CssProperty("box-shadow-spread", value); }
    public static CssPropertyFrag corner(CharSequence value) { return new CssProperty("corner", value); }
    public static CssPropertyFrag corner_block_end(CharSequence value) { return new CssProperty("corner-block-end", value); }
    public static CssPropertyFrag corner_block_end_shape(CharSequence value) { return new CssProperty("corner-block-end-shape", value); }
    public static CssPropertyFrag corner_block_start(CharSequence value) { return new CssProperty("corner-block-start", value); }
    public static CssPropertyFrag corner_block_start_shape(CharSequence value) { return new CssProperty("corner-block-start-shape", value); }
    public static CssPropertyFrag corner_bottom(CharSequence value) { return new CssProperty("corner-bottom", value); }
    public static CssPropertyFrag corner_bottom_left(CharSequence value) { return new CssProperty("corner-bottom-left", value); }
    public static CssPropertyFrag corner_bottom_left_shape(CharSequence value) { return new CssProperty("corner-bottom-left-shape", value); }
    public static CssPropertyFrag corner_bottom_right(CharSequence value) { return new CssProperty("corner-bottom-right", value); }
    public static CssPropertyFrag corner_bottom_right_shape(CharSequence value) { return new CssProperty("corner-bottom-right-shape", value); }
    public static CssPropertyFrag corner_bottom_shape(CharSequence value) { return new CssProperty("corner-bottom-shape", value); }
    public static CssPropertyFrag corner_end_end(CharSequence value) { return new CssProperty("corner-end-end", value); }
    public static CssPropertyFrag corner_end_end_shape(CharSequence value) { return new CssProperty("corner-end-end-shape", value); }
    public static CssPropertyFrag corner_end_start(CharSequence value) { return new CssProperty("corner-end-start", value); }
    public static CssPropertyFrag corner_end_start_shape(CharSequence value) { return new CssProperty("corner-end-start-shape", value); }
    public static CssPropertyFrag corner_inline_end(CharSequence value) { return new CssProperty("corner-inline-end", value); }
    public static CssPropertyFrag corner_inline_end_shape(CharSequence value) { return new CssProperty("corner-inline-end-shape", value); }
    public static CssPropertyFrag corner_inline_start(CharSequence value) { return new CssProperty("corner-inline-start", value); }
    public static CssPropertyFrag corner_inline_start_shape(CharSequence value) { return new CssProperty("corner-inline-start-shape", value); }
    public static CssPropertyFrag corner_left(CharSequence value) { return new CssProperty("corner-left", value); }
    public static CssPropertyFrag corner_left_shape(CharSequence value) { return new CssProperty("corner-left-shape", value); }
    public static CssPropertyFrag corner_right(CharSequence value) { return new CssProperty("corner-right", value); }
    public static CssPropertyFrag corner_right_shape(CharSequence value) { return new CssProperty("corner-right-shape", value); }
    public static CssPropertyFrag corner_shape(CharSequence value) { return new CssProperty("corner-shape", value); }
    public static CssPropertyFrag corner_start_end(CharSequence value) { return new CssProperty("corner-start-end", value); }
    public static CssPropertyFrag corner_start_end_shape(CharSequence value) { return new CssProperty("corner-start-end-shape", value); }
    public static CssPropertyFrag corner_start_start(CharSequence value) { return new CssProperty("corner-start-start", value); }
    public static CssPropertyFrag corner_start_start_shape(CharSequence value) { return new CssProperty("corner-start-start-shape", value); }
    public static CssPropertyFrag corner_top(CharSequence value) { return new CssProperty("corner-top", value); }
    public static CssPropertyFrag corner_top_left(CharSequence value) { return new CssProperty("corner-top-left", value); }
    public static CssPropertyFrag corner_top_left_shape(CharSequence value) { return new CssProperty("corner-top-left-shape", value); }
    public static CssPropertyFrag corner_top_right(CharSequence value) { return new CssProperty("corner-top-right", value); }
    public static CssPropertyFrag corner_top_right_shape(CharSequence value) { return new CssProperty("corner-top-right-shape", value); }
    public static CssPropertyFrag corner_top_shape(CharSequence value) { return new CssProperty("corner-top-shape", value); }
}
