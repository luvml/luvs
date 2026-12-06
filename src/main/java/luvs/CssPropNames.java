package luvs;

/**
 * Property names as values, for transition(..), will_change(..) and transition_property(..): transition(TRANSFORM, s(0.2)).
 * Both {@link CssProp} and {@link V} carry them, so importing both statically is not ambiguous.
 */
public interface CssPropNames {
    String
        BACKGROUND = "background",
        BACKGROUND_COLOR = "background-color",
        COLOR = "color",
        OPACITY = "opacity",
        TRANSFORM = "transform",
        TRANSLATE = "translate",
        SCALE = "scale",
        ROTATE = "rotate",
        WIDTH = "width",
        HEIGHT = "height",
        MAX_WIDTH = "max-width",
        MAX_HEIGHT = "max-height",
        MIN_WIDTH = "min-width",
        MIN_HEIGHT = "min-height",
        PADDING = "padding",
        MARGIN = "margin",
        BORDER = "border",
        BORDER_COLOR = "border-color",
        BORDER_WIDTH = "border-width",
        BORDER_RADIUS = "border-radius",
        BOX_SHADOW = "box-shadow",
        TEXT_SHADOW = "text-shadow",
        PROP_TOP = "top",
        PROP_RIGHT = "right",
        PROP_BOTTOM = "bottom",
        PROP_LEFT = "left",
        FONT_SIZE = "font-size",
        FONT_WEIGHT = "font-weight",
        LINE_HEIGHT = "line-height",
        LETTER_SPACING = "letter-spacing",
        ALL = "all";
}
