package luvs;

/** Part of {@link P}, which inherits these: the CSS properties of Animations, Scroll-driven Animations, Motion Path, Transforms, Transitions, View Transitions on the W3C list (all-properties.en.json, REC/CR/CRD/WD). Use them as P's: import static luvs.P.*. */
public abstract class PMotion extends PMediaAndUi {
    PMotion() {}

    public static CssPropertyFrag animation_composition(CharSequence value) { return new CssProperty("animation-composition", value); }
    public static CssPropertyFrag animation_range(CharSequence value) { return new CssProperty("animation-range", value); }
    public static CssPropertyFrag animation_range_end(CharSequence value) { return new CssProperty("animation-range-end", value); }
    public static CssPropertyFrag animation_range_start(CharSequence value) { return new CssProperty("animation-range-start", value); }
    public static CssPropertyFrag animation_timeline(CharSequence value) { return new CssProperty("animation-timeline", value); }
    public static CssPropertyFrag offset(CharSequence value) { return new CssProperty("offset", value); }
    public static CssPropertyFrag offset_anchor(CharSequence value) { return new CssProperty("offset-anchor", value); }
    public static CssPropertyFrag offset_distance(CharSequence value) { return new CssProperty("offset-distance", value); }
    public static CssPropertyFrag offset_path(CharSequence value) { return new CssProperty("offset-path", value); }
    public static CssPropertyFrag offset_position(CharSequence value) { return new CssProperty("offset-position", value); }
    public static CssPropertyFrag offset_rotate(CharSequence value) { return new CssProperty("offset-rotate", value); }
    public static CssPropertyFrag scroll_timeline(CharSequence value) { return new CssProperty("scroll-timeline", value); }
    public static CssPropertyFrag scroll_timeline_axis(CharSequence value) { return new CssProperty("scroll-timeline-axis", value); }
    public static CssPropertyFrag scroll_timeline_name(CharSequence value) { return new CssProperty("scroll-timeline-name", value); }
    public static CssPropertyFrag timeline_scope(CharSequence value) { return new CssProperty("timeline-scope", value); }
    public static CssPropertyFrag transform_box(CharSequence value) { return new CssProperty("transform-box", value); }
    public static CssPropertyFrag transition_behavior(CharSequence value) { return new CssProperty("transition-behavior", value); }
    public static CssPropertyFrag view_timeline(CharSequence value) { return new CssProperty("view-timeline", value); }
    public static CssPropertyFrag view_timeline_axis(CharSequence value) { return new CssProperty("view-timeline-axis", value); }
    public static CssPropertyFrag view_timeline_inset(CharSequence value) { return new CssProperty("view-timeline-inset", value); }
    public static CssPropertyFrag view_timeline_name(CharSequence value) { return new CssProperty("view-timeline-name", value); }
    public static CssPropertyFrag view_transition_class(CharSequence value) { return new CssProperty("view-transition-class", value); }
    public static CssPropertyFrag view_transition_group(CharSequence value) { return new CssProperty("view-transition-group", value); }
    public static CssPropertyFrag view_transition_name(CharSequence value) { return new CssProperty("view-transition-name", value); }
}
