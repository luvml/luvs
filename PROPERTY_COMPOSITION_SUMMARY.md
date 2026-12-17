# Property composition: how it is built

How to use `props(...)` is in [luvs_patterns.md](luvs_patterns.md#property-composition). This page records how it works inside, for whoever changes luvs.

A group of properties that always travel together, such as the four that truncate text after some lines, is one Java value that can stand wherever a single property can:

```java
static CssPropertyFrags webkitLineClamp(int lines) {
    return props(
        display("-webkit-box"),
        prop("-webkit-line-clamp", String.valueOf(lines)),
        prop("-webkit-box-orient", "vertical"),
        overflow(HIDDEN));
}

card_description.____(
    color("#666"),
    webkitLineClamp(2))
```

## The types

- `CssPropertyFrag` is a sealed interface with two kinds: `CssProperty`, one name and value, and `CssPropertyFrags`, a list of `CssPropertyFrag`. Every property function of `P` returns the interface, and `CssRule` and the selectors' `____(...)` take `CssPropertyFrag...`. It mirrors `CssRuleFrag`, which does the same for rules.
- `CssPropertyFrags.____(...)` adds to a group; `flattened()` collects the single properties, however deep the groups nest. A group writes itself as its flattened properties, one per line.

luvs has no ready-made groups of its own: `webkitLineClamp`, `flexCenter` and the like are a few lines in your project, and the patterns page has them to copy. `CssPropertyFragTest` covers single properties, groups, nesting and use inside a rule.
