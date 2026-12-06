package luvs;

import static luvs.P.*;
import static luvs.V.*;
import static luvs.HtmlTag.*;
import static luvs.CssRules.*;
import static luvs.CssProp.*;
import static luvs.MQ.*;
import static luvs.Selector.*;
import static luvs.Keyframes.*;
import static luvml.E.*;
import static luvml.A.*;
import static luvml.Frags.*;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

/** The snippets of luvs_tutorial.md that 2.6 added, compiled under its import block and rendered. */
class TutorialSnippetsTest {
    enum Cls implements CssClass { card, stack, btn, active, field, word, spinner, btn_primary }
    enum Theme implements CssVariable { primary_color }

    static String css(CharSequence c) { return c.toString().replaceAll("\\s+", " ").trim(); }

    @Test
    void propertiesAndValues() {
        assertEquals("grid-template-columns: repeat(auto-fit, minmax(200px, 1fr));", css(grid_template_columns(repeat(AUTO_FIT, minmax(px(200), fr(1))))));
        assertEquals("font-variant-numeric: lining-nums tabular-nums;", css(font_variant_numeric(LINING_NUMS, TABULAR_NUMS)));
        assertEquals("outline: 2px solid blue;", css(outline(px(2), SOLID, BLUE)));
        assertEquals("background-image: url(\"/img/hero.jpg\");", css(background_image(url("/img/hero.jpg"))));
        assertEquals("transition: opacity 0.3s cubic-bezier(0.4, 0, 0.2, 1);", css(transition(OPACITY, s(0.3), cubic_bezier(0.4, 0, 0.2, 1))));
        assertEquals("animation: blink 1s steps(4) infinite;", css(animation("blink", s(1), steps(4), INFINITE)));
        assertEquals("grid-column: 1 / 3;", css(grid_column(1, 3)));
        assertEquals("align-items: center;", css(align_items(CENTER)));
        assertEquals("scrollbar-gutter: stable;", css(scrollbar_gutter(STABLE)));
        assertEquals("rotate: 45deg;", css(rotate_(deg(45))));
    }

    @Test
    void selectorsVariablesKeyframesMedia() {
        assertEquals(".stack > * + * { margin-top: 1rem; }", css(Cls.stack.child($all).adjacent($all).____(margin_top(rem(1)))));
        assertEquals(".field:focus-within { color: red; }", css(Cls.field.focusWithin().____(color(RED))));
        assertEquals("dialog::backdrop { color: red; }", css(dialog.backdrop().____(color(RED))));
        assertEquals("li::marker { color: red; }", css(li.marker().____(color(RED))));
        assertEquals(".card[disabled] { color: red; }", css(Cls.card.withAttr("disabled").____(color(RED))));
        assertEquals(".card:target { color: red; }", css(Cls.card.asSelector().target().____(color(RED))));
        assertEquals("#app { color: red; }", css(selector("#app").____(color(RED))));
        assertEquals(".btn-primary { color: red; }", css(Cls.btn_primary.____(color(RED))));
        assertEquals("color: var(--primary-color, #000);", css(color(var(Theme.primary_color, "#000"))));
        var spin = keyframes("spin", from(transform(rotate(deg(0)))), to(transform(rotate(deg(360)))));
        assertEquals(".spinner { animation: spin 1s linear infinite; }", css(Cls.spinner.____(animation(spin, s(1), LINEAR, INFINITE))));
        assertEquals("@media (prefers-reduced-motion: reduce) { .card { transition: none; } }", css(media(prefers_reduced_motion(), Cls.card.____(transition(NONE)))));
        assertEquals("@media (min-width: 768px) and (max-width: 1200px) { .card { padding: 2rem; } }",
            css(media(min_width(px(768)).and(max_width(px(1200))), Cls.card.____(padding(rem(2))))));
    }
}
