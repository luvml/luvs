# luvs Tutorial

Type-safe CSS in Java. The Java you write mirrors the CSS it produces, with compile-time checking, IDE navigation (ctrl+click, find-all-references, rename-symbol) and full composability.

> **Surprised by the API? Read [ai-expectations.md](../luvml/ai-expectations.md), and add to it.** It lists each place where what an AI writes by instinct differs from what luvml / luvs does, with the workaround and a proposed fix. The aim is an API that can be written by guess.

## Maven co-ordinates
```
<dependency>
	<groupId>io.github.luvml</groupId>
	<artifactId>luvs</artifactId>
	<version>2.1</version>
</dependency>
```

GitHub repo: https://github.com/luvml/luvml. Related: **[luvml](../luvml/luvml_tutorial.md)** (type-safe HTML; read its "Names" section too, the two libraries share one import set).

## Looking things up: `jacli`

This tutorial teaches the model, not every signature. Ask the compiler instead of guessing or reading jars:

```
jacli api luvs.P                          every property
jacli api --name flex --scope luvml       search declaration names across luvml, luvs and luvx-base
jacli def 'luvs.P#flex_wrap'              every overload of one member (enum and string forms)
```

Run it before passing a raw string to a typed API (`flex_wrap`, `white_space`, `box_shadow` take enums or components, and a string silently discards that) and before `prop(...)` or `selector(...)`. After generating, read the emitted CSS: a rule that compiles is not a rule that works.

## Imports

```java
import static luvs.P.*;            // properties: color(..), margin(..), display(..)
import static luvs.V.*;            // values: px(..), rem(..), deg(..), RED, FLEX, AUTO, ZERO
import static luvs.HtmlTag.*;      // tag selectors: body, div, a ... plus $root, $all
import static luvs.CssRules.*;     // rules(..), forEachRule(..)
import static luvs.CssProp.*;      // property names for transition(..): TRANSFORM, ALL, BACKGROUND
import static luvs.MQ.*;           // media(..), minWidth(..), prefersColorScheme(..)
import static luvs.Selector.*;     // selector(..), grouping(..), for the rare raw selector
import luvs.*;                     // CssClass, CssVariable, CssRules, P, V

import static luvml.E.*;           // only in a file that also builds HTML
import static luvml.A.*;
```

Keyframes, `CssComment`, `CssEmptyLine` have their own static imports, shown where used. Put your code in a named package: Java cannot import from the default package, so `import static app.Styles.*;` needs `package app;`.

## Names that collide

All of these import sets can sit in one file. Four things to know:

- **`color(..)` and `border(..)` are CSS.** The obsolete HTML attributes of the same name live in `luvml.legacy.A`. Five CSS properties share their name with a modern HTML attribute and have a `_` form: `width_`, `height_`, `content_`, `size_`, `translate_`. Typed values work either way (`width(px(10))`), but a string needs the `_` form: `width_("100%")`. If javac says `HtmlAttribute cannot be converted to CssPropertyFrag`, that is the cause. Plain `width("48")` is the `img` attribute.
- **`opacity` and `rotate` exist in both `P` (the property) and `V` (a filter / transform value).** Write `P.opacity(0.5)` and `V.rotate(deg(2))`. `scale(1.05)` and `translate(x, y)` resolve by themselves.
- **A tag selector and your own `CssClass` constant with the same name are ambiguous** (`footer`, `nav`, `main`, `content`). Every tag has a `_` form: `footer_`. Inside the enum that declares the constant, the bare name already means your constant.
- **`div` the element (`luvml.E`) and `div` the selector (`HtmlTag`) coexist**: one is a method, the other a constant.

## Properties and values

Properties mirror CSS names in `snake_case` and return an immutable name-value pair. Every property accepts a `CharSequence`; many also have typed overloads.

```java
color(RED), font_size(px(16)), font_weight(BOLD), text_align(CENTER), line_height(1.6)
margin(px(20), AUTO), padding(rem(1), rem(2)), border(px(1), SOLID, "#ccc"), border_radius(px(8))
display(FLEX), position(ABSOLUTE), width(percent(100)), z_index(10)
flex_direction(COLUMN), justify_content(JC_CENTER), align_items(AI_CENTER), gap(rem(1))
grid_template_columns(grid_repeat(AUTO_FIT, grid_minmax(px(200), fr(1))))
```

Enum constants whose names would clash are prefixed: `JC_CENTER` (justify-content), `AI_CENTER` (align-items), `BC_COLLAPSE`, `TD_NONE`, `OF_COVER`, `OV_AUTO`. Logical properties (`margin_inline`, `padding_block`, `inset_*`, `inline_size`) and the rest of CSS follow the same naming. `important(value)` adds `!important`: `color(important(RED))`.

```java
width(percent(100).minus(px(40)))                  // calc(100% - 40px)
font_size(clamp(rem(1), vw(2), rem(2)))            // also min(), max()
background(linearGradient("red", "blue"))
color(rgba(0, 0, 0, 0.5))                          // also rgb, hsl, hsla, colorMix, rgbFrom ...
transform(scale(1.05).rotate(deg(2)))              // chainable: translateY, skew, rotateX ...
filter(blur(px(5)).brightness(1.2))                // chainable: contrast, grayscale, dropShadow ...
transition(BACKGROUND, s(0.3), EASE_IN_OUT)
box_shadow(ZERO, px(1), px(3), rgba(0, 0, 0, 0.1))
```

Units: `px rem em percent vh vw vmin vmax fr s ms deg cm mm in pt pc`. Keywords: `AUTO ZERO INHERIT INITIAL UNSET REVERT`.

For a property the DSL lacks, `prop("-webkit-line-clamp", "3")` is the escape hatch. Check with `jacli api --name <property>` first; `prop(...)` loses type safety. Newer property families and colour functions: [luvs_properties.md](luvs_properties.md). Bundles of properties (`props(..)`), helper methods and utility-first styles: [luvs_patterns.md](luvs_patterns.md).

## Selectors

Selectors are built fluently from `HtmlTag` constants and your `CssClass` enums, then `____(...)` closes the selector like an opening brace and takes the properties. Never write the selector as a string.

```java
enum Cls implements CssClass { container, card, btn, active }      // enum name = CSS class name; statically imported, so written bare below

container.____(display(FLEX), gap(rem(1)))                         // .container { ... }
container.child(div).____(...)                                     // .container > div
container.descendant(a).____(...)                                  // .container a
container.adjacent(p).____(...)                                    // .container + p
container.sibling(div).____(...)                                   // .container ~ div
btn.and(active).hover().____(...)                                  // .btn.active:hover
nav.descendant(a.hover()).____(...)                                // nav a:hover
input.typeCheckbox().____(...)                                     // input[type="checkbox"]
div.__("data-theme", "dark").__data("id", "7").____(...)           // div[data-theme="dark"][data-id="7"]
$root.____(...)                                                    // :root
$all.____(...)                                                     // *
selector(grouping(table.descendant(th), table.descendant(td))).____(...)    // table th, table td
```

Use the class in HTML with `class_(Cls.container, Cls.card)`. Chainable on `HtmlTag`, `CssClass` and `Selector`: pseudo-classes `hover() focus() active() disabled() checked() firstChild() lastChild() nthChild(..) not(..) notHover()`, pseudo-elements `before() after() firstLine() firstLetter() placeholder() selection()`, attribute selectors `withAttr(name)`, `withAttr(name, value)`, `__(name, value)`, `__type(v)`, `__data(k, v)`, `attrStartsWith / attrEndsWith / attrSubstring / attrContains / attrDashMatch`. `selector("...")` with a raw string exists only for what the chain cannot say, such as `selector(":is(h1, h2)")` or `selector("[dir='rtl']")`; run `jacli api --name <pseudo-or-combinator>` first, because a raw string loses rename-symbol and find-all-references on the class names inside it.

## Rules

`rules(...)` collects rules, media queries, comments and empty lines into one stylesheet; a nested `CssRules` is flattened in place.

```java
import static luvs.CssComment.*;       // comment(..), commentBlock(..): commentBlock leaves an extra blank line before it
import static luvs.CssEmptyLine.*;     // emptyLine()

public static CssRules appRules() {
    return rules(
        commentBlock("=== Base ==="),
        $all.____(margin(ZERO), padding(ZERO)),
        emptyLine(),
        container.____(width(percent(80)), margin(ZERO, AUTO)),
        btn.hover().____(background("#5568d3")));
}
```

```css
/* === Base === */

* {
    margin: 0;
    padding: 0;
}


.container {
    width: 80%;
    margin: 0 auto;
}

.btn:hover {
    background: #5568d3;
}
```

Data-driven rules, which a plain `.css` file cannot do:

```java
forEachRule(categories, cat ->                                // from a Collection
    btn.__data("category-id", cat.id()).____(background_color(cat.color())))

forEachRule(cat -> btn.__data("category-id", cat.id()).____(background_color(cat.color())),
            cat1, cat2, cat3)                                 // or from varargs
```

## Putting the CSS in HTML

A `CssRules` (or a single rule) is a `CharSequence`, so it goes straight into the luvml `style(...)` element, where it is written verbatim. Inline style on one element is `styleAttr(...)`. `style(color("green"))` with properties is a `<style>` element, not an inline style, and renders as garbage without complaint.

```java
head(title("Page"), style(appRules()))                        // <style>.container { ... }</style>

p(styleAttr(color("green"), font_weight(BOLD), padding(em(0.5))), "Styled")
// <p style="color: green; font-weight: bold; padding: 0.5em;">Styled</p>
```

Mistakes between the two libraries fail at runtime with a message that says where the thing belongs: a `CssClass` passed as element content (`div(Cls.card)`) throws and belongs in `class_(...)`; an element passed where luvs expects a value, selector or class name throws. Render every page in at least one test.

## CSS variables

```java
enum Theme implements CssVariable { primary_color, spacing_unit }     // underscores become hyphens

$root.____(primary_color.def("#007bff"), spacing_unit.def(px(20)))    // :root { --primary-color: #007bff; --spacing-unit: 20px; }

color(primary_color.ref())                // color: var(--primary-color)
color(primary_color.ref("#000"))          // color: var(--primary-color, #000)
```

Always `.ref()`: `color(primary_color)` writes the bare name `primary_color`. Without an enum: `color(var("primary-color"))`, `custom_var("theme-bg", "#fff")`.

## Keyframes

```java
import static luvs.Keyframes.*;

var fadeIn = keyframes("fadeIn", from(P.opacity(0)), to(P.opacity(1)));
var bounce = keyframes("bounce",
    frame(0, transform(translateY(ZERO))),
    frame(50, transform(translateY(px(-20)))),
    frame(100, transform(translateY(ZERO))));

rules(fadeIn, card.____(animation(fadeIn.getName(), s(0.5), EASE_IN_OUT)))     // animation: fadeIn 0.5s ease-in-out
```

Pass `fadeIn.getName()`, not `fadeIn`: the `animation(..)` overloads take any `CharSequence`, but a `Keyframes` object passed there writes its whole `@keyframes` block into the property (known bug, see below).

## Media queries

```java
var tablet = media(minWidth(px(768)),
    container.____(padding(rem(2))),
    sidebar.____(display(BLOCK)));                            // @media (min-width: 768px) { ... }

media(minWidth(px(768)).and(maxWidth(px(1200))), ...)         // (min-width: 768px) and (max-width: 1200px)
media(screen().and(minWidth(px(768))), ...)                   // screen and (min-width: 768px)
media(screen().or(print()), ...)                              // screen, print
media(not(print()), ...)                                      // not print
```

Conditions: `minWidth maxWidth minHeight maxHeight` (any unit value), `prefersColorScheme(DARK | LIGHT)`, `prefersReducedMotion()`, `orientation(PORTRAIT | LANDSCAPE)`, `screen()`, `print()`, `all()`. For anything else, `condition("(hover: hover) and (pointer: fine)")` or `feature("resolution", "2dppx")`; `jacli api luvs.MQ` first. `media(..)` takes rules or a whole `CssRules`, and nesting `@media` in `@media` throws.

Dark mode, redefining variables:

```java
media(prefersColorScheme(DARK),
    $root.____(primary_color.def("#90caf9")),
    body.____(background_color("#121212"), color("#e0e0e0")))
```

More at-rules (`@font-face`, `@supports`, `@container`, `@layer`) and their output: [luvs_atrules.md](luvs_atrules.md).

## Organizing styles

Define the class names as an enum and keep the rules in a static method of the same enum. This co-locates names and rules, and a misspelled class is a compile error.

```java
public enum AppStyles implements CssClass {
    container, card, btn;

    public static CssRules appRules() {
        return rules(
            container.____(width(percent(80)), margin(ZERO, AUTO)),
            card.____(background(WHITE), border_radius(px(8)), padding(rem(1.5))),
            btn.____(display(INLINE_BLOCK), padding(rem(0.5), rem(1))));
    }
}
```

Start with the page in a luvml-only file and the styles in a luvs-only file, sharing only the enum. Combine several enums with `rules(AppStyles.appRules(), FormStyles.formRules())`. Co-locating markup and styles in one component, dedicated style files and the rest are in [luvs_patterns.md](luvs_patterns.md). A complete page with variables, hover states and a reset: [luvs_example.md](luvs_example.md).

## Known bugs

- **`CssRule.rule(cssClassEnum, ...)` renders the selector without the dot** (`card {` instead of `.card {`). Write `cssClassEnum.____(...)`, or `CssRule.rule(cssClassEnum.getSelector(), ...)`. Tracked as luvs PRP 10.
- **`animation(keyframes, ...)` writes the whole `@keyframes` block into the property** instead of the name. Use `keyframes.getName()`.
