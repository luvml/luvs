package luvs;

import luvx.NamedEnumCharSeq;

/**
 * Marker interface for CSS class name enums.
 * Enums implementing this become reusable, type-safe CSS class names.
 * Define just the names in enum, define rules separately using .____ or chaining.
 */
public interface CssClass extends NamedEnumCharSeq,
                                   AttributeSelector,
                                   PseudoClassMixin,
                                   NegatedPseudoClassMixin,
                                   PseudoElementMixin,
                                   CombinatorMixin,
                                   SnakePseudoMixin {

    /**
     * The CSS class name: the constant's name with _ as -, as a CssVariable's, so btn_primary is btn-primary;
     * a double __ stays, so card__title (a BEM element) is card__title. luvml 2.7's class_(..) writes the same name.
     */
    default String getClassName() {
        return className(((Enum<?>) this).name());
    }

    /** A plain loop, no split or regex: getClassName() runs in TeaVM browser code too. */
    static String className(String constant) {
        var b = new StringBuilder(constant.length());
        for (var i = 0; i < constant.length(); i++) {
            var c = constant.charAt(i);
            if (c != '_') b.append(c);
            else if (i + 1 < constant.length() && constant.charAt(i + 1) == '_') { b.append("__"); i++; }
            else b.append('-');
        }
        return b.toString();
    }

    /**
     * Returns CSS selector (.className).
     */
    default String getSelector() {
        return "." + getClassName();
    }

    /**
     * For use in class_() attribute.
     */
    @Override
    default String delegatedCharSeqVal() {
        return getClassName();
    }

    /**
     * Returns the CSS selector string for attribute selectors.
     * For CssClass, this is the selector with the dot prefix.
     */
    @Override
    default CharSequence getSelectorString() {
        return getSelector();
    }

    // ========== Fluent Chaining DSL Methods ==========

    /**
     * Creates a Selector starting with this class.
     * Usage: center.asSelector()
     */
    default Selector asSelector() {
        return Selector.selector(this);
    }

    /**
     * Compound selector: .class1.class2 (no space)
     * Usage: primary.and(active).hover() → ".primary.active:hover"
     */
    default Selector and(CssClass other) {
        return Selector.selector(getSelector() + other.getSelector());
    }

    /**
     * Compound selector with multiple classes: .class1.class2.class3 (no spaces)
     * Usage: button.and(primary, active, large) → ".button.primary.active.large"
     */
    default Selector and(CssClass... others) {
        StringBuilder sb = new StringBuilder(getSelector());
        for (CssClass cls : others) {
            sb.append(cls.getSelector());
        }
        return Selector.selector(sb.toString());
    }

    /**
     * Quick rule creation: .className { props }
     * Usage: center.____(color("red"), ...)
     */
    default CssRule ____(CssPropertyFrag... properties) {
        return new CssRule(getSelector(), properties);
    }
}
