package luvs;

import java.util.stream.Stream;

/**
 * Fluent API for building CSS selectors and rules.
 * Implements CharSequence so Selector can be used anywhere a CharSequence is expected.
 *
 * Usage:
 *   selector(center, ">", div).rule(color("blue"), margin(px(10)))
 */
public final class Selector implements CharSequence,
                                        AttributeSelector,
                                        PseudoClassMixin,
                                        NegatedPseudoClassMixin,
                                        PseudoElementMixin,
                                        SnakePseudoMixin,
                                        TagPseudoMixin {

    private final CharSequence[] parts;

    private Selector(CharSequence... parts) {
        this.parts = luvx.NameOnlyCharSeq.requireText(parts, "selector(...)");
        for (var p : parts)
            if (p instanceof String s && s.trim().equalsIgnoreCase("all"))
                throw new IllegalArgumentException("\"all\" (ALL) is a property keyword, not a selector: the universal selector * is $all, as in stack.child($all)");
    }

    /** The selector text of one part: a CssClass is .name, a tag its name, a Selector its whole text. */
    static String textOf(CharSequence part) {
        if (part instanceof CssClass c) return c.getSelector();
        if (part instanceof luvx.DelegatedCharSeq d) return d.delegatedCharSeqVal();
        return part.toString();
    }

    /**
     * Creates a selector from mixed enums and strings.
     * Only accepts CharSequence - strings or enum constants implementing DelegatedCharSeq.
     */
    public static Selector selector(CharSequence... parts) {
        return new Selector(parts);
    }

    /**
     * Grouping selector: combines selectors with comma separation.
     * Usage: grouping(h1, h2, h3) → "h1, h2, h3"
     * Usage: selector(grouping(table.descendant(th), table.descendant(td))).____(...)
     *        → "table th, table td { ... }"
     */
    /** The same as {@link #grouping(CharSequence...)}: group(h1, h2, h3) is h1, h2, h3. */
    public static Selector group(CharSequence... selectors) {
        return grouping(selectors);
    }

    public static Selector grouping(CharSequence... selectors) {
        luvx.NameOnlyCharSeq.requireText(selectors, "grouping(...)");
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < selectors.length; i++) {
            if (i > 0) sb.append(", ");
            CharSequence sel = selectors[i];
            if (sel instanceof CssClass) {
                sb.append(((CssClass) sel).getSelector());
            } else {
                sb.append(sel);
            }
        }
        return new Selector(new CharSequence[]{sb.toString()});
    }

    public CssRule ____(CssPropertyFrag... properties) {
        return rule(properties);
    }

    /**
     * Creates a CSS rule from this selector with properties.
     */
    public CssRule rule(CssPropertyFrag... properties) {
        return new CssRule(build(), properties);
    }

    /**
     * Returns the built selector string for attribute selectors.
     */
    @Override
    public CharSequence getSelectorString() {
        return build();
    }

    // ========== Chaining DSL Methods ==========

    /**
     * Child combinator: current > child
     * Usage: selector(container).child(div)
     * Usage: selector(container).child(div, highlight) for .container > div.highlight
     */
    public Selector child(CharSequence... childElements) {
        CharSequence[] newParts = Stream.concat(
            Stream.of(parts),
            Stream.concat(Stream.of(">"), Stream.of(childElements))
        ).toArray(CharSequence[]::new);
        return new Selector(newParts);
    }

    /**
     * Descendant combinator: current descendant
     */
    public Selector descendant(CharSequence descendantElement) {
        return new Selector(Stream.concat(
            Stream.of(parts),
            Stream.of(descendantElement)
        ).toArray(CharSequence[]::new));
    }

    /**
     * Adjacent sibling combinator: current + sibling
     */
    public Selector adjacent(CharSequence siblingElement) {
        return new Selector(Stream.concat(
            Stream.of(parts),
            Stream.of("+", siblingElement)
        ).toArray(CharSequence[]::new));
    }

    /**
     * General sibling combinator: current ~ sibling
     */
    public Selector sibling(CharSequence siblingElement) {
        return new Selector(Stream.concat(
            Stream.of(parts),
            Stream.of("~", siblingElement)
        ).toArray(CharSequence[]::new));
    }

    // Pseudo-class, negated pseudo-class, and pseudo-element methods inherited from mixin interfaces

    /**
     * Builds the CSS selector string.
     * CssClass constants get dot prefix, plain strings used as-is.
     */
    public String build() {
        return Stream.of(parts)
            .map(part -> {
                if (part instanceof CssClass) {
                    return "." + ((CssClass) part).getClassName();
                }
                if (part instanceof luvx.DelegatedCharSeq) {
                    return ((luvx.DelegatedCharSeq) part).delegatedCharSeqVal();
                }
                return part.toString();
            })
            .reduce("", (a, b) -> a.isEmpty() ? b : a + " " + b)
            .trim();
    }

    @Override
    public String toString() {
        return build();
    }

    // ========== CharSequence Implementation ==========

    @Override
    public int length() {
        return toString().length();
    }

    @Override
    public char charAt(int index) {
        return toString().charAt(index);
    }

    @Override
    public CharSequence subSequence(int start, int end) {
        return toString().subSequence(start, end);
    }

}
