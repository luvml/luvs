# luvs properties and modern CSS

Moved out of luvs_tutorial.md: examples of the newer property families and colour functions. Most properties take a `CharSequence`; run `jacli api --name <property>` to see whether a typed overload (an enum or a unit value) exists before writing a string.

## New CSS Properties

### Backdrop Filter & Clip Path

```java
// Backdrop filter (glassmorphism)
modal.____(
    backdrop_filter("blur(10px) saturate(180%)")
); // .modal { backdrop-filter: blur(10px) saturate(180%); }

// Clip path (complex shapes)
polygon.____(
    clip_path("polygon(50% 0%, 100% 50%, 50% 100%, 0% 50%)")
); // .polygon { clip-path: polygon(50% 0%, 100% 50%, 50% 100%, 0% 50%); }
```

### Scroll Properties

```java
// Smooth scrolling
body.____(
    scroll_behavior("smooth")
);

// Scroll snap
container.____(
    scroll_snap_type("y mandatory"),
    scroll_snap_align("start"),
    scroll_snap_stop("always"),
    scroll_margin(px(20)),
    scroll_padding(px(10), px(20)),
    overscroll_behavior("contain")
);
```

### Performance Hints

```java
animated_element.____(
    will_change("transform", "opacity"),  // Hint browser about changes
    contain("layout style"),              // Containment for performance
    content_visibility("auto")            // Render only visible content
);
```

### Interaction Properties

```java
text_element.____(
    user_select("none"),       // Prevent text selection
    pointer_events("none"),    // Disable pointer interactions
    touch_action("pan-y")      // Touch gesture handling
);
```

### Aspect Ratio

```java
// Video container with 16:9 ratio
video_wrapper.____(
    aspect_ratio(16, 9)  // Helper method
);

// Image with square ratio
avatar.____(
    aspect_ratio("1 / 1")  // String format
);
```

### Logical Properties

Modern, internationalization-friendly properties:

```java
article.____(
    // Margins (adapt to writing direction)
    margin_inline(px(20)),         // Left/right in LTR, top/bottom in vertical
    margin_inline_start(px(10)),   // Left in LTR, right in RTL
    margin_block(px(30)),          // Top/bottom in horizontal writing

    // Padding
    padding_inline(px(20)),
    padding_block(px(10)),

    // Borders
    border_inline("1px solid black"),
    border_block_start_color("red"),

    // Positioning
    inset_inline_start(px(0)),     // left in LTR, right in RTL
    inset_block_end(px(10)),       // bottom in horizontal

    // Size
    inline_size(percent(100)),     // width in horizontal
    block_size("auto"),            // height in horizontal
    max_inline_size(px(600))
);
```

### Text Decoration

```java
link.____(
    text_decoration_color("blue"),
    text_decoration_style("wavy"),
    text_decoration_thickness(px(2)),
    text_underline_offset(px(3))
);
```

### Grid Named Areas

```java
layout.____(
    grid_template_areas(
        "\"header header header\"\n" +
        "\"sidebar main main\"\n" +
        "\"footer footer footer\""
    )
);

header_el.____(
    grid_area("header")
);
```

## Advanced CSS Features

### Color Functions

**color-mix()** - Mix colors in various color spaces:

```java
import static luvs.V.*;

div.____(
    color(colorMix("in srgb", "red", "50%", "blue")),
    // → color: color-mix(in srgb, red 50%, blue);

    background(colorMix("in oklch", "blue", "blue")),  // 50/50 default
    // → background: color-mix(in oklch, blue, blue);

    border_color(colorMix("in hsl", "red", "30%", "yellow", "70%"))
    // → border-color: color-mix(in hsl, red 30%, yellow 70%);
);
```

Color spaces: `"in srgb"`, `"in oklch"`, `"in hsl"`, `"in hwb"`, `"in lab"`, `"in oklab"`, `"in lch"`

**Relative Color Syntax** - Derive new colors from existing:

```java
div.____(
    // Derive from RGB
    color(rgbFrom("var(--primary)", "r g b / 0.5")),
    // → color: rgb(from var(--primary) r g b / 0.5);

    // Derive from HSL with modifications
    background(hslFrom("blue", "h s calc(l * 1.2)")),
    // → background: hsl(from blue h s calc(l * 1.2));

    // Modern OKLCH color space
    border_color(oklchFrom("var(--accent)", "l c h / 0.8")),
    // → border-color: oklch(from var(--accent) l c h / 0.8);

    // OKLAB
    box_shadow(oklabFrom("#ff0000", "l a b / 0.6"))
    // → box-shadow: oklab(from #ff0000 l a b / 0.6);
);
```

### Text Wrapping

```java
h1.____(
    P.text_wrap("balance")  // Balance line lengths in headings
);

p.____(
    P.text_wrap("pretty")   // Better line breaks for paragraphs
);
```

### Subgrid

```java
parent.____(
    display(GRID),
    grid_template_columns("repeat(3, 1fr)")
);

// Child inherits parent's grid tracks
child.____(
    display(GRID),
    grid_template_columns(V.SUBGRID),  // Aligns with parent
    grid_template_rows(V.SUBGRID)
);
```
