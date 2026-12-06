package luvs;

import luvs.values.*;

/** Part of {@link V}, which inherits these: every constant of the value enums under its plain CSS name (WRAP, ITALIC, COVER), and the prefixed families (JC_, AI_, OV_ ...) complete. Use them as V's: import static luvs.V.*. */
public abstract class VAliases extends VKeywordsText {
    VAliases() {}

    public static final AlignItems
        AI_BASELINE = AlignItems.BASELINE,
        AI_STRETCH = AlignItems.STRETCH;

    public static final BorderCollapse
        SEPARATE = BorderCollapse.SEPARATE;

    public static final BorderStyle
        BS_SOLID = BorderStyle.SOLID,
        BS_DASHED = BorderStyle.DASHED,
        BS_DOTTED = BorderStyle.DOTTED,
        BS_DOUBLE = BorderStyle.DOUBLE,
        DOUBLE = BorderStyle.DOUBLE,
        BS_GROOVE = BorderStyle.GROOVE,
        GROOVE = BorderStyle.GROOVE,
        BS_RIDGE = BorderStyle.RIDGE,
        RIDGE = BorderStyle.RIDGE,
        BS_INSET = BorderStyle.INSET,
        INSET = BorderStyle.INSET,
        BS_OUTSET = BorderStyle.OUTSET,
        OUTSET = BorderStyle.OUTSET;

    public static final Color
        BROWN = Color.BROWN,
        GREY = Color.GREY,
        DARK_RED = Color.DARK_RED,
        DARK_GREEN = Color.DARK_GREEN,
        DARK_BLUE = Color.DARK_BLUE,
        DARK_ORANGE = Color.DARK_ORANGE,
        DARK_GREY = Color.DARK_GREY,
        LIGHT_GREY = Color.LIGHT_GREY,
        LIGHT_GREEN = Color.LIGHT_GREEN,
        LIGHT_PINK = Color.LIGHT_PINK,
        LIGHT_CORAL = Color.LIGHT_CORAL,
        LIGHT_YELLOW = Color.LIGHT_YELLOW,
        NAVY = Color.NAVY,
        TEAL = Color.TEAL,
        CYAN = Color.CYAN,
        MAGENTA = Color.MAGENTA,
        MAROON = Color.MAROON,
        OLIVE = Color.OLIVE,
        LIME = Color.LIME,
        AQUA = Color.AQUA,
        SILVER = Color.SILVER,
        GOLD = Color.GOLD,
        INDIGO = Color.INDIGO,
        VIOLET = Color.VIOLET,
        CRIMSON = Color.CRIMSON,
        CORAL = Color.CORAL,
        SALMON = Color.SALMON,
        KHAKI = Color.KHAKI,
        LAVENDER = Color.LAVENDER,
        PLUM = Color.PLUM,
        BEIGE = Color.BEIGE,
        IVORY = Color.IVORY,
        SNOW = Color.SNOW,
        AZURE = Color.AZURE,
        TOMATO = Color.TOMATO,
        ORCHID = Color.ORCHID,
        TAN = Color.TAN,
        WHEAT = Color.WHEAT,
        PERU = Color.PERU,
        CHOCOLATE = Color.CHOCOLATE,
        SIENNA = Color.SIENNA;

    public static final Cursor
        DEFAULT = Cursor.DEFAULT,
        CROSSHAIR = Cursor.CROSSHAIR,
        ZOOM_IN = Cursor.ZOOM_IN,
        ZOOM_OUT = Cursor.ZOOM_OUT;

    public static final Display
        TABLE = Display.TABLE,
        TABLE_ROW = Display.TABLE_ROW,
        TABLE_CELL = Display.TABLE_CELL,
        CONTENTS = Display.CONTENTS;

    public static final FlexWrap
        NOWRAP = FlexWrap.NOWRAP,
        WRAP = FlexWrap.WRAP,
        WRAP_REVERSE = FlexWrap.WRAP_REVERSE;

    public static final FontStyle
        ITALIC = FontStyle.ITALIC,
        OBLIQUE = FontStyle.OBLIQUE;

    public static final JustifyContent
        JC_FLEX_START = JustifyContent.FLEX_START,
        JC_FLEX_END = JustifyContent.FLEX_END,
        JC_SPACE_BETWEEN = JustifyContent.SPACE_BETWEEN,
        JC_SPACE_AROUND = JustifyContent.SPACE_AROUND,
        JC_SPACE_EVENLY = JustifyContent.SPACE_EVENLY;

    public static final ObjectFit
        FILL = ObjectFit.FILL,
        CONTAIN = ObjectFit.CONTAIN,
        COVER = ObjectFit.COVER,
        OF_SCALE_DOWN = ObjectFit.SCALE_DOWN;

    public static final Overflow
        OV_VISIBLE = Overflow.VISIBLE,
        OV_HIDDEN = Overflow.HIDDEN,
        OV_SCROLL = Overflow.SCROLL,
        OV_CLIP = Overflow.CLIP;

    public static final Resize
        RS_HORIZONTAL = Resize.HORIZONTAL,
        RS_VERTICAL = Resize.VERTICAL;

    public static final TextDecoration
        TD_UNDERLINE = TextDecoration.UNDERLINE,
        TD_OVERLINE = TextDecoration.OVERLINE,
        OVERLINE = TextDecoration.OVERLINE,
        TD_LINE_THROUGH = TextDecoration.LINE_THROUGH;

    public static final WhiteSpace
        PRE = WhiteSpace.PRE,
        PRE_WRAP = WhiteSpace.PRE_WRAP,
        PRE_LINE = WhiteSpace.PRE_LINE;
}
