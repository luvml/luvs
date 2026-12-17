# luvs Tutorial

Type-safe CSS in Java. The Java you write mirrors the CSS it produces, with compile-time checking, IDE navigation (ctrl+click, find-all-references, rename-symbol) and full composability.

> **Surprised by the API? Read [ai-expectations.md](https://github.com/luvml/luvml/blob/main/ai-expectations.md), and add to it.** It lists each place where what an AI writes by instinct differs from what luvml / luvs does, with the workaround and a proposed fix. The aim is an API that can be written by guess.

## Maven co-ordinates
```
<dependency>
	<groupId>io.github.luvml</groupId>
	<artifactId>luvs</artifactId>
	<version>2.6</version>
</dependency>
```

With luvml, use luvml 2.7 or later, which writes a class constant in `class_(..)` the way luvs does.

GitHub repo: https://github.com/luvml/luvs. Related: **[luvml](https://github.com/luvml/luvml/blob/main/luvml_tutorial.md)** (type-safe HTML; read its "Names" section too, the two libraries share one import set).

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
import static luvs.V.*;            // values: px(..), rem(..), deg(..), RED, FLEX, AUTO, ZERO, WRAP, TRANSFORM
import static luvs.HtmlTag.*;      // tag selectors: body, div, a ... plus $root, $all
import static luvs.CssRules.*;     // rules(..), forEachRule(..), highlight(..)
import static luvs.CssProp.*;      // property names for transition(..): TRANSFORM, ALL (V has them too)
import static luvs.Keyframes.*;    // keyframes(..), from(..), to(..), frame(..)
import static luvs.MQ.*;           // media(..), minWidth(..), prefersColorScheme(..)
import static luvs.Selector.*;     // selector(..), grouping(..), for the rare raw selector
import luvs.*;                     // CssClass, CssVariable, CssRules, P, V

import static luvml.E.*;           // only in a file that also builds HTML
import static luvml.A.*;
import static luvml.Frags.*;       // frags(..), if_(..)
import luvx.Frag_I;
```

This block is complete: with it nothing needs qualifying.

`CssComment` and `CssEmptyLine` have their own static imports, shown where used. Put your code in a named package: Java cannot import from the default package, so `import static app.Styles.*;` needs `package app;`.

## Names that collide

All of these import sets can sit in one file. Four things to know:

- **`color(..)` and `border(..)` are CSS.** The obsolete HTML attributes of the same name live in `luvml.legacy.A`. Five CSS properties share their name with a modern HTML attribute and have a `_` form: `width_`, `height_`, `content_`, `size_`, `translate_`. Typed values work either way (`width(px(10))`), but a string needs the `_` form: `width_("100%")`, `content_("")`. If javac says `HtmlAttribute cannot be converted to CssPropertyFrag`, that is the cause. Plain `width("48")` is the `img` attribute, `content("x")` the `meta` one.
- **Inside an enum that implements `CssClass`**, its pseudo-class methods hide the luvml attributes of the same name: in markup there, write `checked_(..)`, `disabled_()`, `required_()`, `placeholder_(..)`, `name_(..)`. There `highlight(..)` is the class's own `::highlight` (`CssRules.highlight(..)` for the bare one) and `not(..)` the pseudo-class (`MQ.not(..)` for media).
- **A tag selector and your own `CssClass` constant with the same name are ambiguous** (`footer`, `nav`, `main`, `content`). Every tag has a `_` form: `footer_`. Inside the enum that declares the constant, the bare name already means your constant.
- **`div` the element (`luvml.E`) and `div` the selector (`HtmlTag`) coexist**: one is a method, the other a constant.

## Properties and values

Properties mirror CSS names in `snake_case` (a `-` in CSS is a `_`) and return an immutable name-value pair. Every CSS property of the W3C list has one (`font_variant_numeric`, `text_wrap`, `scrollbar_gutter` ...); `rotate_` is the property, `rotate(..)` the transform function. Every property accepts a `CharSequence`; many also have typed overloads.

```java
color(RED), font_size(px(16)), font_weight(600), text_align(CENTER), line_height(1.6)
margin(px(20), AUTO), padding(rem(1), rem(2)), border(px(1), SOLID, "#ccc"), border_radius(px(8))
display(FLEX), position(ABSOLUTE), width(percent(100)), z_index(10), inset(0), margin(0, AUTO)
flex_direction(COLUMN), flex_wrap(WRAP), justify_content(SPACE_BETWEEN), align_items(CENTER), gap(px(8), px(16))
flex(1), flex(0, 0, px(240)), flex_shrink(0), grid_column(span(2)), grid_column(1, 3)
grid_template_columns(repeat(3, fr(1))), grid_template_columns(px(200), fr(1))
grid_template_columns(repeat(AUTO_FIT, minmax(px(200), fr(1))))
```

**Keywords are constants named as in CSS**, upper case with `_` for `-`: `WRAP NOWRAP ITALIC COVER CONTAIN SPACE_BETWEEN TABULAR_NUMS BALANCE MONOSPACE SANS_SERIF INFINITE FORWARDS TABLE POINTER NOT_ALLOWED ODD EVEN`. Each works with every property. The older prefixed names (`JC_CENTER`, `AI_CENTER`, `FW_WRAP`, `FS_ITALIC`, `OF_COVER`, `OV_AUTO`, `TD_NONE` ...) still work. `ALL` is the keyword `all`, never the selector `*` (that is `$all`).

**Several parts are several arguments**: `gap(px(8), px(16))`, `outline(px(2), SOLID, BLUE)`, `transform(translateY(px(1)), scale(0.98))`, `filter(grayscale(1), brightness(0.8))`, `font_variant_numeric(LINING_NUMS, TABULAR_NUMS)`. Several whole values (shadows, transitions, animations) are comma separated for you: `box_shadow(shadow(0, px(1), px(3), BLACK), shadow(0, px(4), px(8), BLACK))`, `transition(BACKGROUND_COLOR, s(0.2), EASE, TRANSFORM, s(0.2), EASE)` is `background-color 0.2s ease, transform 0.2s ease`.

**Numbers:** unitless properties take a number (`flex(1)`, `opacity(0.5)`, `z_index(10)`, `font_weight(600)`, `line_height(1.6)`). A length is `px(16)`, `rem(1)` ...; the bare number `0` is allowed (`margin(0)`, `top(0)`), any other bare number throws.

`important(..)` adds `!important`: `color(important(RED))`, `z_index(important(9999))`, or on the property: `display(NONE).important()`.

```java
width(percent(100).minus(px(40)))                  // calc(100% - 40px); calc(..) around it is fine
font_size(clamp(rem(1), vw(2), rem(2)))            // also min(), max()
background(linear_gradient(deg(135), "#667eea", "#764ba2"))   // also linearGradient, radial_gradient, conic_gradient
color(rgba(0, 0, 0, 0.5))                          // also hex("#222") or just "#222", rgb, hsl, hsla, color_mix ...
transform(scale(1.05).rotate(deg(2)))              // chainable: translateY (translate_y), skew, rotateX ...
filter(blur(px(5)).brightness(1.2))                // chainable: contrast, grayscale, drop_shadow ...
transition(BACKGROUND, s(0.3), EASE_IN_OUT)        // timing: EASE, LINEAR, cubic_bezier(..), steps(4)
background_image(url("/img/hero.jpg"))             // url("/img/hero.jpg")
content_("")                                       // content: ""; plain text is quoted for you
```

Units: `px rem em percent vh vw vmin vmax fr s ms deg cm mm in pt pc`. Keywords for every property: `AUTO NONE ZERO INHERIT INITIAL UNSET REVERT`.

For a property the DSL lacks, `prop("-webkit-line-clamp", "3")` is the escape hatch. Check with `jacli api --name <property>` first; `prop(...)` loses type safety. Newer property families and colour functions: [luvs_properties.md](luvs_properties.md). Bundles of properties (`props(..)`), helper methods and utility-first styles: [luvs_patterns.md](luvs_patterns.md).

## Selectors

Selectors are built fluently from `HtmlTag` constants and your `CssClass` enums, then `____(...)` closes the selector like an opening brace and takes the properties. Never write the selector as a string.

```java
enum Cls implements CssClass { container, card, btn, active }      // enum name = CSS class name (_ as -); statically imported, so written bare below

container.____(display(FLEX), gap(rem(1)))                         // .container { ... }
container.child(div).____(...)                                     // .container > div
container.descendant(a).____(...)                                  // .container a
container.adjacent(p).____(...)                                    // .container + p
container.sibling(div).____(...)                                   // .container ~ div
btn.and(active).hover().____(...)                                  // .btn.active:hover
nav.descendant(a.hover()).____(...)                                // nav a:hover
input.typeCheckbox().____(...)                                     // input[type="checkbox"]
input.attr("type", "checkbox").____(...), button.attr("disabled")   // on a tag; on a class: card.withAttr("disabled")
div.__("data-theme", "dark").__data("id", "7").____(...)           // div[data-theme="dark"][data-id="7"]
$root.____(...)                                                    // :root
$all.____(...), stack.child($all).adjacent($all)                   // *   and   .stack > * + *
h1.or(h2, h3).____(...)                                            // h1, h2, h3   (also grouping(..), group(..))
li.nth_child(ODD), btn.focus_visible(), field.focusWithin()        // snake_case or camelCase, both exist
card.has(img), dialog.backdrop(), li.marker()                      // :has(img), ::backdrop, ::marker
highlight("match").____(...), word.highlight("match")              // ::highlight(match), .word::highlight(match)
selector("#app").____(...)                                         // an id: style by class where you can
```

**A `_` in a class constant is a `-` in CSS**, as in a `CssVariable`: `btn_primary` is `.btn-primary`; a double `__` stays, so `card__title` is `.card__title`. luvml 2.7's `class_(btn_primary)` writes the same `btn-primary` (luvml 2.6 wrote `btn_primary`: use luvs 2.6 with luvml 2.7). A script that adds the class by hand writes `btn-primary`, or better `btn_primary.getClassName()`.

Use the class in HTML with `class_(Cls.container, Cls.card)`. Chainable on `HtmlTag`, `CssClass` and `Selector`: pseudo-classes `hover() focus() focusVisible() focusWithin() active() visited() disabled() checked() firstChild() lastChild() onlyChild() firstOfType() lastOfType() nthChild(..) nthOfType(..) nthLastChild(..) not(..) notHover() has(..) where(..) placeholderShown() userInvalid() popoverOpen()`, pseudo-elements `before() after() firstLine() firstLetter() placeholder() selection() backdrop() fileSelectorButton() highlight(..)`, each hyphenated one also in snake_case (`focus_visible()`), attribute selectors `withAttr(name)`, `withAttr(name, value)`, `__(name, value)`, `__type(v)`, `__data(k, v)`, `attrStartsWith / attrEndsWith / attrSubstring / attrContains / attrDashMatch` (also `attr_starts_with` ...). Tags and selectors also have `attr(..) target() link() open() lang(..) dir(..) is(..) marker() part(..)` and `and(..)` (`btn.hover().and(active)` is `.btn:hover.active`); a class reaches them through `card.asSelector()`. `selector("...")` with a raw string exists only for what the chain cannot say; run `jacli api --name <pseudo-or-combinator>` first, because a raw string loses rename-symbol and find-all-references on the class names inside it.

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

color(primary_color)                      // color: var(--primary-color), the same as primary_color.ref() or var(primary_color)
color(primary_color.ref("#000"))          // color: var(--primary-color, #000), the same as var(primary_color, "#000")
```

`set(..)` is the same as `def(..)`. Without an enum: `color(var("primary-color"))`, `custom_var("theme-bg", "#fff")`.

## Keyframes

```java
var fadeIn = keyframes("fadeIn", from(opacity(0)), to(opacity(1)));
var bounce = keyframes("bounce",
    frame(0, transform(translateY(ZERO))),
    frame(50, transform(translateY(px(-20)))),
    frame(100, transform(translateY(ZERO))));

rules(fadeIn, card.____(animation(fadeIn, s(0.5), EASE_IN_OUT)))     // animation: fadeIn 0.5s ease-in-out
spinner.____(animation(spin, s(1), LINEAR, INFINITE))                // a Keyframes value is its name: spin 1s linear infinite
```

## Media queries

```java
var tablet = media(minWidth(px(768)),
    container.____(padding(rem(2))),
    sidebar.____(display(BLOCK)));                            // @media (min-width: 768px) { ... }

media(minWidth(px(768)).and(maxWidth(px(1200))), ...)         // (min-width: 768px) and (max-width: 1200px)
media(max_width(px(600)), ...)                                // a declaration is the feature: (max-width: 600px)
media(min_width(px(768)).and(max_width(px(1200))), ...)       // the same as the minWidth line above
media(prefers_reduced_motion(), ...)                          // (prefers-reduced-motion: reduce); also prefersReducedMotion()
media(screen().and(minWidth(px(768))), ...)                   // screen and (min-width: 768px)
media(screen().or(print()), ...)                              // screen, print
media(not(print()), ...)                                      // not print
```

Conditions: `minWidth maxWidth minHeight maxHeight` (any unit value) or any declaration (`max_width(px(600))`), `prefersColorScheme(DARK | LIGHT)` (`prefers_color_scheme`), `prefersReducedMotion()`, `orientation(PORTRAIT | LANDSCAPE)`, `screen()`, `print()`, `all()`. For anything else, `condition("(hover: hover) and (pointer: fine)")` or `feature("resolution", "2dppx")`; `jacli api luvs.MQ` first. `media(..)` takes rules or a whole `CssRules`, and nesting `@media` in `@media` throws.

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
