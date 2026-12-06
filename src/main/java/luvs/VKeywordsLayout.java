package luvs;

/** Part of {@link V}, which inherits these: CSS keywords for layout, box, background, cursor, animation and other properties, under their CSS names in upper case with _ for - (SPACE_BETWEEN, TABULAR_NUMS). Use them as V's: import static luvs.V.*. */
public abstract class VKeywordsLayout extends VFunctions {
    VKeywordsLayout() {}

    // display
    public static final String
        FLOW_ROOT = "flow-root",
        LIST_ITEM = "list-item",
        TABLE_COLUMN = "table-column",
        TABLE_CAPTION = "table-caption",
        TABLE_HEADER_GROUP = "table-header-group",
        TABLE_FOOTER_GROUP = "table-footer-group",
        TABLE_ROW_GROUP = "table-row-group",
        TABLE_COLUMN_GROUP = "table-column-group",
        INLINE_TABLE = "inline-table",
        RUBY = "ruby";

    // float
    public static final String
        INLINE_START = "inline-start",
        INLINE_END = "inline-end";

    // align-items
    public static final String
        FIRST = "first",
        LAST = "last",
        SELF_START = "self-start",
        SELF_END = "self-end",
        ANCHOR_CENTER = "anchor-center";

    // place-content
    public static final String
        SAFE = "safe",
        UNSAFE = "unsafe";

    // grid-auto-flow
    public static final String
        DENSE = "dense";

    // grid-template-columns
    public static final String
        MASONRY = "masonry",
        MIN_CONTENT = "min-content",
        MAX_CONTENT = "max-content",
        FIT_CONTENT = "fit-content";

    // background-repeat
    public static final String
        REPEAT = "repeat",
        REPEAT_X = "repeat-x",
        REPEAT_Y = "repeat-y",
        NO_REPEAT = "no-repeat",
        SPACE = "space",
        ROUND = "round";

    // background-attachment
    public static final String
        LOCAL = "local";

    // background-clip
    public static final String
        PADDING_BOX = "padding-box";

    // cursor
    public static final String
        PROGRESS = "progress",
        COL_RESIZE = "col-resize",
        ROW_RESIZE = "row-resize",
        EW_RESIZE = "ew-resize",
        NS_RESIZE = "ns-resize",
        NESW_RESIZE = "nesw-resize",
        NWSE_RESIZE = "nwse-resize",
        COPY = "copy",
        ALIAS = "alias",
        CONTEXT_MENU = "context-menu",
        CELL = "cell",
        VERTICAL_TEXT = "vertical-text",
        NO_DROP = "no-drop",
        ALL_SCROLL = "all-scroll";

    // appearance
    public static final String
        BASE_SELECT = "base-select";

    // animation-direction
    public static final String
        ALTERNATE = "alternate",
        REVERSE = "reverse",
        ALTERNATE_REVERSE = "alternate-reverse";

    // animation-fill-mode
    public static final String
        FORWARDS = "forwards",
        BACKWARDS = "backwards";

    // animation-iteration-count
    public static final String
        INFINITE = "infinite";

    // transition-behavior
    public static final String
        ALLOW_DISCRETE = "allow-discrete";

    // will-change
    public static final String
        SCROLL_POSITION = "scroll-position";

    // scroll-behavior
    public static final String
        SMOOTH = "smooth";

    // scroll-snap-type
    public static final String
        MANDATORY = "mandatory",
        PROXIMITY = "proximity";

    // scrollbar-gutter
    public static final String
        BOTH_EDGES = "both-edges";

    // touch-action
    public static final String
        MANIPULATION = "manipulation",
        PAN_X = "pan-x",
        PAN_Y = "pan-y",
        PINCH_ZOOM = "pinch-zoom";

    // mix-blend-mode
    public static final String
        PLUS_LIGHTER = "plus-lighter";

    // image-rendering
    public static final String
        HIGH_QUALITY = "high-quality";

    // transform-box
    public static final String
        FILL_BOX = "fill-box",
        STROKE_BOX = "stroke-box",
        VIEW_BOX = "view-box";

    // contain
    public static final String
        CONTENT = "content",
        SIZE = "size",
        INLINE_SIZE = "inline-size";

    // break-inside
    public static final String
        AVOID = "avoid",
        AVOID_PAGE = "avoid-page",
        AVOID_COLUMN = "avoid-column";

    // break-before
    public static final String
        PAGE = "page",
        ALWAYS = "always",
        RECTO = "recto",
        VERSO = "verso";

    // box-decoration-break
    public static final String
        SLICE = "slice",
        CLONE = "clone";

    // forced-color-adjust
    public static final String
        PRESERVE_PARENT_COLOR = "preserve-parent-color";

    // print-color-adjust
    public static final String
        ECONOMY = "economy",
        EXACT = "exact";

    // :nth-child(..), :nth-of-type(..)
    public static final String
        ODD = "odd",
        EVEN = "even";
}
