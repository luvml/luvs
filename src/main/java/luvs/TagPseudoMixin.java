package luvs;

/**
 * Selector methods on HtmlTag and Selector only: button.attr("disabled"), input.attr("type", "checkbox"), a.target(),
 * details.open(), li.marker(), btn.hover().and(active). A CssClass enum does not get these, because inside its body they
 * would hide luvml's attr(..), lang(..), open() and P's marker(..); there write card.withAttr("disabled") or card.asSelector().target().
 */
public interface TagPseudoMixin {
    CharSequence getSelectorString();

    private Selector with(String pseudo) { return Selector.selector(getSelectorString() + pseudo); }

    default Selector attr(CharSequence name) { return with("[" + name + "]"); }
    default Selector attr(CharSequence name, CharSequence value) { return with("[" + name + "=\"" + CssText.str(value) + "\"]"); }
    default Selector target() { return with(":target"); }
    default Selector link() { return with(":link"); }
    default Selector open() { return with(":open"); }
    default Selector lang(String code) { return with(":lang(" + code + ")"); }
    default Selector dir(String direction) { return with(":dir(" + direction + ")"); }
    default Selector is(CharSequence... selectors) { return with(":is(" + Selector.grouping(selectors) + ")"); }
    default Selector marker() { return with("::marker"); }
    default Selector part(String name) { return with("::part(" + name + ")"); }

    /** A compound selector: btn.hover().and(active) is .btn:hover.active, input.and(invalid) is input.invalid. */
    default Selector and(CharSequence... more) {
        var b = new StringBuilder(getSelectorString());
        for (var m : more) b.append(Selector.textOf(m));
        return Selector.selector(b.toString());
    }
}
