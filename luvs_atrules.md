# luvs at-rules

Moved out of luvs_tutorial.md: `@font-face`, `@supports`, `@container` and `@layer`. Keyframes and `@media` are in the tutorial. Every example here was compiled and its output checked.

All of these blocks go straight into `rules(...)` next to ordinary rules (today that goes through the deprecated `rules(Object...)` overload, so javac prints a deprecation warning). Import each of these classes statically only when you use it: `ContainerQuery` and `MQ` both define `minWidth` / `maxWidth`, and `Supports` and `MQ` both define `condition`, so two of them imported unqualified make the call ambiguous. Otherwise qualify the call (`Supports.supports(...)`, `ContainerQuery.container(...)`).

## Font faces (`FontFace`)

```java
import static luvs.FontFace.*;
import static luvs.FontDisplay.*;

var customFont = fontFace(
    fontFamily("MyCustomFont"),
    src(urlFormat("fonts/myfont.woff2", "woff2")),
    fontWeight("400"),
    fontStyle("normal"),
    fontDisplay(SWAP));
```

```css
@font-face {
    font-family: "MyCustomFont";
    src: url("fonts/myfont.woff2") format("woff2");
    font-weight: 400;
    font-style: normal;
    font-display: swap;
}
```

Multiple sources with fallbacks:

```java
fontFace(
    fontFamily("Inter"),
    src(
        local("Inter"),
        urlFormat("fonts/inter.woff2", "woff2"),
        urlFormat("fonts/inter.woff", "woff"),
        url("fonts/inter.ttf")),
    fontWeight(300, 900),            // variable font weight range
    unicodeRange("U+0000-00FF"));
```

Descriptors: `fontFamily(name)` (required, auto-quoted), `src(sources...)` (required), `fontWeight(weight)` or `fontWeight(min, max)`, `fontStyle(style)`, `fontDisplay(display)` (`SWAP`, `BLOCK`, `FALLBACK`, `OPTIONAL`, `AUTO`), `unicodeRange(range)`, `fontStretch(value)`, `fontVariant(value)`.

Source helpers: `url(path)`, `format(type)` (`"woff2"`, `"woff"`, `"truetype"`, `"opentype"`, `"svg"`), `local(name)`, `urlFormat(path, format)`. Use `urlFormat` for a url with a format hint: `src(url(..), format(..))` renders the two as separate comma-separated sources, which is not what a format hint means.

## Feature queries (`Supports`)

Progressive enhancement with `@supports`:

```java
import static luvs.Supports.*;

supports(
    property("display", "grid"),
    container.____(display(GRID)))
```

```css
@supports (display: grid) {
    .container {
        display: grid;
    }
}
```

Logical operators:

```java
// AND (instance method)
supports(
    property("display", "flex").and(property("gap", "1rem")),
    div.____(display(FLEX), gap(rem(1))))
// @supports ((display: flex)) and ((gap: 1rem)) { ... }

// OR
supports(
    property("backdrop-filter", "blur(10px)").or(property("-webkit-backdrop-filter", "blur(10px)")),
    modal.____(backdrop_filter("blur(10px)")))
// @supports ((backdrop-filter: blur(10px))) or ((-webkit-backdrop-filter: blur(10px))) { ... }

// NOT (static method)
supports(
    SupportsCondition.not(property("display", "grid")),
    div.____(display(FLEX)))
// @supports not ((display: grid)) { ... }
```

The doubled parentheses are valid CSS. Condition types: `property(name, value)`, `selector(":has(a)")` (renders `selector(:has(a))`), and `condition(raw)` for a raw condition string, e.g. `condition("(display: grid)")`.

## Container queries (`ContainerQuery`)

Container-based responsive design:

```java
import static luvs.ContainerQuery.*;

// Make an element a query container
div.____(
    P.container_type("inline-size"),   // size | inline-size | normal
    P.container_name("card"))          // optional name
// shorthand: P.container("inline-size / myContainer")

// Anonymous container query
container(
    minWidth(px(400)),
    card.____(display(GRID), grid_template_columns("1fr 1fr")))
```

```css
div {
    container-type: inline-size;
    container-name: card;
}

@container (min-width: 400px) {
    .card {
        display: grid;
        grid-template-columns: 1fr 1fr;
    }
}
```

Query a named container:

```java
container("sidebar", minWidth(px(300)), nav.____(display(BLOCK)))
// @container sidebar (min-width: 300px) { ... }
```

Size conditions: `minWidth`, `maxWidth`, `minHeight`, `maxHeight`, `minInlineSize`, `maxInlineSize`, `minBlockSize`, `maxBlockSize`. Other conditions: `aspectRatio("16/9")`, `orientation("portrait")`, `condition(raw)`.

Logical operators:

```java
// AND: @container ((min-width: 400px)) and ((max-width: 800px)) { ... }
container(minWidth(px(400)).and(maxWidth(px(800))), card.____(padding(rem(2))))

// OR: @container ((min-width: 600px)) or ((orientation: landscape)) { ... }
container(minWidth(px(600)).or(orientation("landscape")), grid.____(grid_template_columns("repeat(3, 1fr)")))

// NOT (static method): @container not ((min-width: 400px)) { ... }
container(ContainerCondition.not(minWidth(px(400))), card.____(flex_direction(COLUMN)))
```

## Cascade layers (`Layer`)

Control CSS specificity with `@layer`:

```java
import static luvs.Layer.*;

layerOrder("reset", "base", "components", "utilities");     // @layer reset, base, components, utilities;

layer($all.____(box_sizing(BORDER_BOX)))                    // anonymous: @layer { * { box-sizing: border-box; } }

layer("reset", body.____(margin(ZERO), padding(ZERO)))      // named: @layer reset { body { ... } }

layer("components.button", btn.____(padding(rem(1))))       // nested: @layer components.button { .btn { ... } }
```

A complete stylesheet. Styles outside any layer have the highest priority:

```java
rules(
    layerOrder("reset", "base", "theme", "components", "utilities"),   // lowest to highest priority

    layer("reset", $all.____(margin_block(ZERO), padding_inline(ZERO))),
    layer("base", body.____(font_family("system-ui"), line_height("1.5"))),
    layer("components", btn.____(padding(rem(0.5), rem(1)), border_radius(px(4)))),

    important.____(color(RED)))                                        // unlayered: wins over every layer
```

```css
@layer reset, base, theme, components, utilities;

@layer reset {
    * {
        margin-block: 0;
        padding-inline: 0;
    }
}

@layer base {
    body {
        font-family: system-ui;
        line-height: 1.5;
    }
}

@layer components {
    .btn {
        padding: 0.5rem 1rem;
        border-radius: 4px;
    }
}

.important {
    color: red;
}
```
