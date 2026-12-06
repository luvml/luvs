package luvs;

/**
 * More pseudo-classes and pseudo-elements, on HtmlTag, CssClass and Selector: btn.focusVisible(), li.nthChild(2),
 * card.has(img), input.placeholderShown(), dialog.backdrop(), word.highlight("match").
 */
public interface MorePseudoMixin {
    CharSequence getSelectorString();

    private Selector with(String pseudo) { return Selector.selector(getSelectorString() + pseudo); }
    private Selector with(String pseudo, CharSequence argument) { return with(pseudo + "(" + Selector.textOf(argument) + ")"); }

    default Selector focusVisible() { return with(":focus-visible"); }
    default Selector focusWithin() { return with(":focus-within"); }
    default Selector visited() { return with(":visited"); }
    default Selector anyLink() { return with(":any-link"); }
    default Selector firstOfType() { return with(":first-of-type"); }
    default Selector lastOfType() { return with(":last-of-type"); }
    default Selector onlyChild() { return with(":only-child"); }
    default Selector onlyOfType() { return with(":only-of-type"); }
    default Selector nthChild(int n) { return with(":nth-child", Integer.toString(n)); }
    default Selector nthOfType(int n) { return with(":nth-of-type", Integer.toString(n)); }
    default Selector nthLastChild(CharSequence n) { return with(":nth-last-child", n); }
    default Selector nthLastChild(int n) { return with(":nth-last-child", Integer.toString(n)); }
    default Selector nthLastOfType(CharSequence n) { return with(":nth-last-of-type", n); }
    default Selector placeholderShown() { return with(":placeholder-shown"); }
    default Selector indeterminate() { return with(":indeterminate"); }
    default Selector inRange() { return with(":in-range"); }
    default Selector outOfRange() { return with(":out-of-range"); }
    default Selector userInvalid() { return with(":user-invalid"); }
    default Selector userValid() { return with(":user-valid"); }
    default Selector autofill() { return with(":autofill"); }
    default Selector popoverOpen() { return with(":popover-open"); }
    default Selector modal() { return with(":modal"); }
    default Selector fullscreen() { return with(":fullscreen"); }
    default Selector defined() { return with(":defined"); }
    /** card.has(img) is .card:has(img). */
    default Selector has(CharSequence relativeSelector) { return with(":has", relativeSelector); }
    default Selector where(CharSequence... selectors) { return with(":where", Selector.grouping(selectors)); }
    default Selector backdrop() { return with("::backdrop"); }
    default Selector fileSelectorButton() { return with("::file-selector-button"); }
    /** A selector list: h1.or(h2, h3) is h1, h2, h3, the same as grouping(h1, h2, h3). */
    default Selector or(CharSequence... more) {
        var all = new CharSequence[more.length + 1];
        all[0] = Selector.selector(getSelectorString());
        System.arraycopy(more, 0, all, 1, more.length);
        return Selector.grouping(all);
    }
    /** word.highlight("match") is .word::highlight(match), for the CSS Custom Highlight API. */
    default Selector highlight(String name) { return with("::highlight", name); }
}
