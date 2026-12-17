# luvs patterns

Ways to organize a larger stylesheet, reusable property bundles and utility-first styles. None of this is needed to write your first stylesheet. Every example here was compiled and its output checked.

## Start simple, then migrate to co-located components

Separated files and co-located files aren't rival choices — they're the start and the end of one migration path. Begin with the layout that has the least friction, and move toward co-location only as the UI earns it.

**1. Start separated (the simplest thing that works).** A page is a render method in a luvml-only file plus a stylesheet in a luvs-only file, sharing just the `CssClass` enum. Each file imports one library, so nothing needs disambiguating. This is the right starting point for a brand-new page or a server-rendered view: easy to read top to bottom, fast to write. Most pages can happily stay here.

**2. Extract helpers as it grows.** When the render method gets long, break it into `private static` helper methods (still in the same file). When you notice 5+ class names sharing a prefix and a chunk of markup that always travels with them, that cluster is a component waiting to be born. CSS is still in its own file at this point.

**3. Co-locate into a Vue-style component.** Once that chunk is a genuinely self-contained, reusable unit, promote it to a *component*: an enum implementing `CssClass` that owns **both** its template (its `render()`-style method) **and** its `styles()`, in one file — the Single-File-Component feel, but type-safe Java. Now markup and CSS live side by side in one file that imports `E.*`/`A.*` **and** `P.*`/`V.*`. You migrate *because of locality*: the template, its class names, and its styles now change, move, and reuse as a single unit, instead of being scattered across two files you have to keep in sync.

**4. Share when reused.** When a component appears on 2+ pages, lift it to a shared location. At that point register its `styles()` **once** for the whole app rather than from every page that uses it — otherwise the same rules get emitted multiple times.

The arc is a deliberate trade: step 1 optimizes for *least friction*; steps 3–4 optimize for *locality and reuse* (everything about a component in one place). Don't co-locate prematurely; let the duplication and the "these always change together" pressure tell you when a page-section has become a component.

## Organization patterns

The enum with a companion `styles()` method is in the tutorial. Variations:

**A `static final` field instead of a method.** CSS rules are static and don't change at runtime, so you can hold them in a field rather than recompute on each call: `public static final CssRules appRules = rules(...);`. Upside: built once, not re-initialised per request; downside: never garbage-collected. Both are minor — use whichever reads better.

### Dedicated style files

For larger apps, organize styles into separate files by concern (similar to traditional CSS files, but with all the IDE benefits). Declare constants without repeating `public static final` on every line; this is a deliberate pro-tip to keep the file light:

```java
// Colors.java - central color palette
public final class Colors {
    public static final String
        PRIMARY = "#667eea",
        PRIMARY_DARK = "#5568d3",
        TEXT_DARK = "#333",
        BORDER_LIGHT = "#ddd",
        BG_LIGHT = "#f5f5f5"
    ;
}

// AppStyles.java - main layout and component styles
public enum AppStyles implements CssClass {
    header, nav, main, card, footer;   // inside this enum nav means the class; the tag selector is nav_
    public static CssRules appRules() { ... }
}

// FormStyles.java - form-specific styles
public enum FormStyles implements CssClass {
    form_container, input_field, submit_btn;
    public static CssRules formRules() { ... }
}
```

Then assemble:

```java
var page = html(
    head(style(rules(
        AppStyles.appRules(),
        FormStyles.formRules()))),
    body(...));
```

This is similar to splitting CSS across multiple `.css` files, but with the advantage of compile-time safety and IDE navigation across all files.

A rule with several properties reads best with one property per line, as in a `.css` file, and an IDE that colours each pair of brackets differently (rainbow brackets) makes the nesting easy to follow:

```java
public static CssRules appRules() {
    return rules(

        main.____(
            width(percent(80)),
            margin(ZERO, AUTO)
        ),

        card.____(
            background(WHITE),
            border_radius(px(8)),
            padding(rem(1.5))
        )
    );
}
```

### Co-located component styles

Define styles right next to the HTML component that uses them, similar to scoped styles in Vue or styled-components:

```java
public class CardComponent {
    enum S implements CssClass { card, card_title, card_body; }

    public static Frag_I<?> render(String title, String content) {
        return div(class_(S.card),
            h2(class_(S.card_title), title),
            div(class_(S.card_body), content));
    }

    public static CssRules styles() {
        return rules(
            S.card.____(background(WHITE), border_radius(px(8))),
            S.card_title.____(color(PRIMARY), font_size(rem(1.5))),
            S.card_body.____(color(TEXT_MEDIUM)));
    }
}
```

(`Frag_I` is `luvx.Frag_I`; `PRIMARY` and `TEXT_MEDIUM` are your own constants.)

### Mix and match

`rules(...)` composes rules, `CssRules`, media queries and comments, so you can freely combine:

```java
CssRules allStyles = rules(
    globalResetRules(),                             // from a utility
    AppStyles.appRules(),                           // from a dedicated style file
    CardComponent.styles(),                         // co-located with component
    forEachRule(categories, cat -> ...),            // data-driven rules
    body.____(font_family("Arial", "sans-serif")));  // one-off inline rule
```

## Property composition

Compose multiple properties into reusable fragments with `props()`. Useful for vendor prefixes, common patterns, design system utilities.

```java
public static CssPropertyFrags webkitLineClamp(int lines) {
    return props(
        display("-webkit-box"),
        prop("-webkit-line-clamp", String.valueOf(lines)),
        prop("-webkit-box-orient", "vertical"),
        overflow(HIDDEN));
}

// Use alongside regular properties (flattens transparently)
card_description.____(
    color("#666"),
    webkitLineClamp(3),  // expands to 4 properties
    margin(rem(1)))
```

Common patterns:

```java
// Flexbox centering
public static CssPropertyFrags flexCenter() {
    return props(display(FLEX), justify_content(JC_CENTER), align_items(AI_CENTER));
}

// Absolute overlay (covers entire parent)
public static CssPropertyFrags absoluteCover() {
    return props(position(ABSOLUTE), top(ZERO), right(ZERO), bottom(ZERO), left(ZERO));
}

// Fragments can nest
public static CssPropertyFrags cardBase() {
    return props(background(WHITE), flexCenter(), padding(rem(2)));
}
```

## Custom CSS functions

Reusable CSS patterns are plain Java methods. They work with static values (not runtime state), and keep a design consistent:

```java
// A button variant: base, hover and disabled rules in one call
public static CssRules buttonVariant(CssClass cls, String bg, String hoverBg) {
    return rules(
        cls.____(background(bg), color(WHITE), border(NONE), padding(rem(0.75), rem(1.5)),
                 border_radius(px(6)), cursor(POINTER), transition("background 0.2s")),
        cls.hover().____(background(hoverBg)),
        cls.disabled().____(opacity(0.5), cursor(NOT_ALLOWED)));
}

rules(
    buttonVariant(btn_primary, "#007bff", "#0056b3"),
    buttonVariant(btn_danger, "#dc3545", "#bd2130"))
```

```css
.btn-primary { background: #007bff; color: white; border: none; padding: 0.75rem 1.5rem; border-radius: 6px; cursor: pointer; transition: background 0.2s; }
.btn-primary:hover { background: #0056b3; }
.btn-primary:disabled { opacity: 0.5; cursor: not-allowed; }
/* ... and the same three rules for .btn-danger */
```

More examples:

```java
// Responsive spacing utility: one class, three breakpoints
public static CssRules spacing(CssClass cls, int sm, int md, int lg) {
    return rules(
        cls.____(padding(px(sm))),
        media(minWidth(px(768)), cls.____(padding(px(md)))),
        media(minWidth(px(1024)), cls.____(padding(px(lg)))));
}

// Card elevation levels
public static CssPropertyFrag elevation(int level) {
    return box_shadow(ZERO, px(level * 2), px(level * 4), rgba(0, 0, 0, 0.1 * level));
}

card_1.____(elevation(1));  // subtle shadow
card_3.____(elevation(5));  // strong shadow
```

This gives you reusability (define once), type safety (the compiler catches errors), refactorability (IDE rename works across all usages) and composability (combine functions into larger patterns).

## Utility-first patterns (Tailwind / UnoCSS style)

Utility-first CSS with Java's compile-time safety, IDE navigation (ctrl+click, find-all-references), parameterization and data-driven generation.

**Approach 1: pre-declared enum (full Tailwind pattern).** Define all utilities upfront as enum constants with a switch mapping:

```java
public enum Tw implements CssClass {
    flex, items_center, justify_between, rounded_lg;   // ~50-100 utilities in a real project

    CssPropertyFrag[] props() {
        return switch (this) {
            case flex            -> new CssPropertyFrag[]{display(FLEX)};
            case items_center    -> new CssPropertyFrag[]{align_items(AI_CENTER)};
            case justify_between -> new CssPropertyFrag[]{justify_content(SPACE_BETWEEN)};
            case rounded_lg      -> new CssPropertyFrag[]{border_radius(px(8))};
        };
    }

    public static CssRules allRules() {
        return rules(Arrays.stream(values()).map(tw -> tw.____(tw.props())).toArray(CssRule[]::new));
    }
}
```

Usage: `div(class_(flex, items_center, justify_between, rounded_lg), ...)` — identical to Tailwind but type-safe (compile error on typos, IDE refactoring works).

**Approach 2: dynamic utilities with an auto-registry.** A small `Uc` class that you write once in your project (it is not part of the library): it implements `CharSequence` for use in `class_()` and records each instance it creates in a static registry. Factory functions then create utilities on demand, and only the utilities that were used are emitted, so there is no purge step:

```java
public static Uc $p(int n)  { return uc("p_" + n, padding(rem(SCALE[n]))); }   // $p(4) -> .p_4 { padding: 1rem; }
public static Uc $flex()    { return uc("flex", display(FLEX)); }
```

Usage: `div(class_($p(4), $flex(), $rounded(8), $shadow(2)), ...)`.

**Shortcuts (UnoCSS-style).** Combine utilities into named components:

```java
enum Shortcut implements CssClass {
    btn, card;
    public static CssRules allRules() {
        return rules(
            btn.____(display(INLINE_BLOCK), padding(rem(0.5), rem(1)), border_radius(px(8))),
            card.____(background(WHITE), padding(rem(1.5))));
    }
}
```

**Rule generators.** Multi-rule patterns (base, hover, disabled) are the `buttonVariant` method above.

**Compared with Tailwind / UnoCSS:** the same workflow (small composable classes, co-located with the HTML) plus compile-time checking, IDE navigation, parameterized utilities (`$p(n)` rather than a fixed `p-4`), data-driven generation (`forEachRule`), no purge step and no runtime cost.
