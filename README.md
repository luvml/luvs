# luvs

**Type-safe Java CSS generation, with compile-time checking, IDE navigation (ctrl+click, find-all-references, rename-symbol), and full composability.**

```java
package app;

import static luvs.P.*;         // properties: color(..), margin(..)
import static luvs.V.*;         // values: px(..), rem(..), WHITE, AUTO
import static luvs.HtmlTag.*;   // tag selectors: body, a, $root, $all
import static luvs.CssRules.*;  // rules(..)
import luvs.*;

enum Styles implements CssClass {
    container, card;

    static CssRules sheet() {
        return rules(
            body.____(font_family("system-ui", "sans-serif")),
            container.____(max_width(px(600)), margin(rem(2), AUTO)),
            card.____(
                background(WHITE),
                border_radius(px(8)),
                box_shadow(ZERO, px(2), px(8), rgba(0, 0, 0, 0.1))),
            card.hover().____(transform(translateY(px(-2)))));
    }
}
```

`System.out.println(Styles.sheet())` prints:

```css
body {
    font-family: system-ui, sans-serif;
}

.container {
    max-width: 600px;
    margin: 2rem auto;
}

.card {
    background: white;
    border-radius: 8px;
    box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);
}

.card:hover {
    transform: translateY(-2px);
}
```

```xml
<dependency>
    <groupId>io.github.luvml</groupId>
    <artifactId>luvs</artifactId>
    <version>2.6</version>
</dependency>
```

**Requires:** JDK 21+ · depends only on [luvx-char_sequence](https://github.com/luvml/luvx-char_sequence). Together with [luvml](https://github.com/luvml/luvml), use luvml 2.7 or later.

Put the code in a named package: Java cannot static-import from the default package, and the class names are meant to be imported that way.

## Why luvs?

CSS class names are enum constants, not strings. Rename one in the IDE and every use changes, in the stylesheet and in the page; misspell one and it does not compile:

```java
html(
    head(title("Cards"), style(Styles.sheet())),
    body(div(class_(Styles.container),
        div(class_(Styles.card), "Type-safe"))))
```

`style(...)` and `class_(...)` here are luvml's. A `_` in a constant is written as a `-` in CSS and in the page: `card_title` is `.card-title`.

## Coverage

**Every CSS property** on the W3C's Recommendation track (Working Draft or later), about 680 of them, named as in CSS with `_` for `-`: `grid_template_columns`, `text_wrap`, `scrollbar_gutter`. A test checks that list. For anything newer or vendor-specific there is `prop("-webkit-line-clamp", "3")`.

**Keywords as constants** — `FLEX`, `SPACE_BETWEEN`, `NOWRAP`, `BALANCE`, `INFINITE` — and the value functions: lengths, `calc`, `clamp`, `minmax`, `repeat`, gradients, transforms, filters, shadows, colour functions (`rgb`, `hsl`, `color-mix`, relative colours).

**Selectors built in Java** — `nav.descendant(a.hover())`, `btn.and(active)`, `li.nth_child(ODD)`, `card.has(img)`, `input.attr("type", "checkbox")` — with the combinators, pseudo-classes and pseudo-elements.

**At-rules** — `@media`, `@keyframes`, `@font-face`, `@supports`, `@container`, `@layer`, `@page`.

**CSS variables** as enum constants: `primary.def("#007bff")` in `:root`, `color(primary)` writes `color: var(--primary)`.

## Core Concepts

Three main entry points: **`P`** (properties — `color()`, `margin()`, ...), **`V`** (values — `px(10)`, `rem(1.5)`, constants `FLEX`, `BOLD`, ...), **`Selector`** (a fluent builder — `.hover()`, `.and(...)`, `.child(...)`, `.descendant(...)`). `____(...)` closes a selector like an opening brace and takes the properties. Supporting types: `CssClass`, `HtmlTag`, `CssRule`, `CssRules`, `CssVariable`, `Keyframes`, `MQ`, `FontFace`, `Supports`, `ContainerQuery`, `Layer`.

## Documentation

- [`luvs_tutorial.md`](luvs_tutorial.md) — the full tutorial: properties, values, selectors, rules, variables, keyframes, media queries, and the names that collide.
- [`luvs_example.md`](luvs_example.md) — one complete page with luvml.
- [`luvs_patterns.md`](luvs_patterns.md) — organizing a larger stylesheet, reusable bundles of properties, utility-first styles.
- [`luvs_atrules.md`](luvs_atrules.md) — `@font-face`, `@supports`, `@container`, `@layer`.
- [`luvs_properties.md`](luvs_properties.md) — the newer property families and colour functions.

Where the API differs from what a coding agent (or a person) writes by guess is recorded in luvml's [`ai-expectations.md`](https://github.com/luvml/luvml/blob/main/ai-expectations.md), and measured in [`ai-bias/`](ai-bias/README.md).

## Related Projects

- **[luvml](https://github.com/luvml/luvml)** — the companion type-safe HTML DSL luvs is designed to sit alongside
- **[luvtea](https://github.com/luvml/luvtea)** — luvml and luvs in the browser, through TeaVM
- **[luvue](https://github.com/luvml/luvue)** — type-safe Vue.js template directives

## License

Apache License 2.0 — see [LICENSE](LICENSE).
