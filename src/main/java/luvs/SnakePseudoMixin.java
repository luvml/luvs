package luvs;

/**
 * The hyphenated pseudo-classes and pseudo-elements also in snake_case, as properties are spelled (font_size):
 * li.nth_child("odd"), btn.focus_visible(), p.first_line(). Each is the camelCase method of the same name.
 */
public interface SnakePseudoMixin extends PseudoClassMixin, PseudoElementMixin, MorePseudoMixin, AttributeSelector {
    default Selector with_attr(CharSequence attr) { return withAttr(attr); }
    default Selector with_attr(CharSequence attr, CharSequence value) { return withAttr(attr, value); }
    default Selector attr_starts_with(CharSequence attr, CharSequence value) { return attrStartsWith(attr, value); }
    default Selector attr_ends_with(CharSequence attr, CharSequence value) { return attrEndsWith(attr, value); }
    default Selector attr_contains(CharSequence attr, CharSequence value) { return attrContains(attr, value); }
    default Selector attr_substring(CharSequence attr, CharSequence value) { return attrSubstring(attr, value); }
    default Selector attr_dash_match(CharSequence attr, CharSequence value) { return attrDashMatch(attr, value); }
    default Selector first_child() { return firstChild(); }
    default Selector last_child() { return lastChild(); }
    default Selector nth_child(CharSequence n) { return nthChild(n); }
    default Selector nth_child(int n) { return nthChild(n); }
    default Selector nth_of_type(CharSequence n) { return nthOfType(n); }
    default Selector nth_of_type(int n) { return nthOfType(n); }
    default Selector nth_last_child(CharSequence n) { return nthLastChild(n); }
    default Selector nth_last_child(int n) { return nthLastChild(n); }
    default Selector nth_last_of_type(CharSequence n) { return nthLastOfType(n); }
    default Selector first_of_type() { return firstOfType(); }
    default Selector last_of_type() { return lastOfType(); }
    default Selector only_child() { return onlyChild(); }
    default Selector only_of_type() { return onlyOfType(); }
    default Selector read_only() { return readOnly(); }
    default Selector read_write() { return readWrite(); }
    default Selector focus_visible() { return focusVisible(); }
    default Selector focus_within() { return focusWithin(); }
    default Selector any_link() { return anyLink(); }
    default Selector placeholder_shown() { return placeholderShown(); }
    default Selector in_range() { return inRange(); }
    default Selector out_of_range() { return outOfRange(); }
    default Selector user_invalid() { return userInvalid(); }
    default Selector user_valid() { return userValid(); }
    default Selector popover_open() { return popoverOpen(); }
    default Selector first_letter() { return firstLetter(); }
    default Selector first_line() { return firstLine(); }
    default Selector file_selector_button() { return fileSelectorButton(); }
}
