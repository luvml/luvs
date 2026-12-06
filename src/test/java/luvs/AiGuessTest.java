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

/**
 * What a model wrote by guess in ai-bias/ (Claude Haiku, 2026-12-06), under the tutorial's whole import block, luvml included.
 * Each line was a compile error or wrong CSS in luvs 2.5.
 */
class AiGuessTest {
    enum Cls implements CssClass { card, btn, active, stack, stripes, word, btn_primary, card__title }
    enum Theme implements CssVariable { primary, gap_size }

    static void css(String expected, CharSequence actual) {
        assertEquals(expected, actual.toString().replaceAll("\\s+", " ").trim());
    }

    @Test
    void wrongOutputIn25() {
        css("font-weight: 600;", font_weight(600));
        css("transition: background-color 0.2s ease, transform 0.2s ease;", transition(BACKGROUND_COLOR, s(0.2), EASE, TRANSFORM, s(0.2), EASE));
        css("transition: transform 0.2s, box-shadow 0.2s;", transition(TRANSFORM, s(0.2), BOX_SHADOW, s(0.2)));
        css("transition: all 0.15s ease-in-out;", transition(ALL, s(0.15), EASE_IN_OUT));
        css("color: var(--primary);", color(Theme.primary));
        css("content: \"\";", content_(""));
        css("content: \"→\";", content_("→"));
        css("content: none;", content_(NONE));
        css("content: attr(data-label);", content_("attr(data-label)"));
        assertThrows(IllegalArgumentException.class, () -> Cls.stack.child(ALL));
        css(".btn-primary { color: red; }", Cls.btn_primary.____(color(RED)));
        css(".card__title { color: red; }", Cls.card__title.____(color(RED)));
        css(".btn-primary:hover, .card__title { color: red; }", Cls.btn_primary.hover().or(Cls.card__title).____(color(RED)));
        assertEquals("<p class=\"btn-primary card__title\"></p>", luvml.o.HtmlRenderer.asString(p(class_(Cls.btn_primary, Cls.card__title))));
    }

    @Test
    void numbersAsBefore() {
        css("16px 1.5px 16.0px 0 0.2s 300ms 1s 1fr 1.5fr", spaced(px(16), px(1.5), px(16.0), px(0.0), s(0.2), ms(300), s(1.0), fr(1), fr(1.5)));
        css("var(--x) var(--x, red)", var("x") + " " + var("x", RED));
    }

    static String spaced(CharSequence... values) {
        return String.join(" ", java.util.Arrays.stream(values).map(Object::toString).toList());
    }

    @Test
    void valuesUnderTheirCssNames() {
        css("flex-wrap: wrap;", flex_wrap(WRAP));
        css("white-space: nowrap;", white_space(NOWRAP));
        css("font-style: italic;", font_style(ITALIC));
        css("object-fit: cover;", object_fit(COVER));
        css("justify-content: space-between;", justify_content(JC_SPACE_BETWEEN));
        css("overflow: hidden;", overflow(OV_HIDDEN));
        css("font-variant-numeric: tabular-nums;", font_variant_numeric(TABULAR_NUMS));
        css("text-wrap: balance;", text_wrap(BALANCE));
        css("font-family: monospace;", font_family(MONOSPACE));
        css("display: table;", display(TABLE));
        css("animation: spin 1s linear infinite;", animation("spin", s(1), LINEAR, INFINITE));
        css("color: #222;", color(hex("#222")));
        css("background: var(--primary);", background(var(Theme.primary)));
        css("color: var(--primary, blue);", color(var(Theme.primary, BLUE)));
        css("--gap-size: 12px;", Theme.gap_size.set(px(12)));
        css("width: calc(100% - 2rem);", width(calc(percent(100).minus(rem(2)))));
        css("background: linear-gradient(135deg, #667eea, #764ba2);", background(linear_gradient(deg(135), "#667eea", "#764ba2")));
        css("transform: translateY(1px) scale(0.98);", transform(translate_y(px(1)), scale(0.98)));
    }

    @Test
    void severalValuesAndNumbers() {
        css("gap: 8px 16px;", gap(px(8), px(16)));
        css("flex: 1;", flex(1));
        css("flex: 0 0 240px;", flex(0, 0, px(240)));
        css("flex-shrink: 0;", flex_shrink(0));
        css("margin: 0 auto;", margin(0, AUTO));
        css("inset: 0;", inset(0));
        css("top: 0;", top(0));
        assertThrows(IllegalArgumentException.class, () -> margin(16));
        css("grid-template-columns: repeat(3, 1fr);", grid_template_columns(repeat(3, fr(1))));
        css("grid-template-columns: repeat(2, 1fr);", grid_template_columns(grid_repeat(2, fr(1))));
        css("grid-template-columns: 200px 1fr;", grid_template_columns(px(200), fr(1)));
        css("grid-column: span 2;", grid_column(span(2)));
        css("box-shadow: 0 1px 3px rgba(0, 0, 0, 0.12), 0 1px 2px rgba(0, 0, 0, 0.24);",
            box_shadow(shadow(0, px(1), px(3), rgba(0, 0, 0, 0.12)), shadow(ZERO, px(1), px(2), rgba(0, 0, 0, 0.24))));
        css("box-shadow: 0 4px 12px black;", box_shadow(ZERO, px(4), px(12), BLACK));
        css("filter: grayscale(1) brightness(0.8);", filter(grayscale(1), brightness(0.8)));
        css("outline: 2px solid #0d6efd;", outline(px(2), SOLID, "#0d6efd"));
        css("z-index: 2147483000 !important;", z_index(important(2147483000)));
        css("display: none !important;", display(NONE).important());
    }

    @Test
    void selectorsAndAtRules() {
        css(".card:focus-visible { outline: 0; }", Cls.card.focus_visible().____(outline(0)));
        css(".card:focus-visible { outline: 0; }", Cls.card.focusVisible().____(outline(0)));
        css(".stripes li:nth-child(odd) { color: red; }", Cls.stripes.descendant(li.nth_child(ODD)).____(color(RED)));
        css("input[type=\"checkbox\"] { color: red; }", input.attr("type", "checkbox").____(color(RED)));
        css("button[disabled] { color: red; }", button.attr("disabled").____(color(RED)));
        css("a[href^=\"http\"] { color: red; }", a.attr_starts_with("href", "http").____(color(RED)));
        css("h1, h2, h3 { margin-top: 0; }", h1.or(h2, h3).____(margin_top(0)));
        css("h1, h2, h3 { margin-top: 0; }", group(h1, h2, h3).____(margin_top(0)));
        css("::highlight(match) { color: red; }", highlight("match").____(color(RED)));
        css(".word::highlight(match) { color: red; }", Cls.word.highlight("match").____(color(RED)));
        css(".btn:hover.active { color: red; }", Cls.btn.hover().and(Cls.active).____(color(RED)));
        css(".card:has(img) { color: red; }", Cls.card.has(img).____(color(RED)));
        css("@media (max-width: 600px) { .card { padding: 8px; } }", media(max_width(px(600)), Cls.card.____(padding(px(8)))));
        css("@media (min-width: 768px) and (max-width: 1024px) { .card { padding: 8px; } }",
            media(min_width(px(768)).and(max_width(px(1024))), Cls.card.____(padding(px(8)))));
        css("@media (prefers-reduced-motion: reduce) { * { animation: none; } }", media(prefers_reduced_motion(REDUCE), $all.____(animation(NONE))));
        css("@media (prefers-color-scheme: dark) { :root { --primary: #111; } }", media(prefers_color_scheme(DARK), $root.____(Theme.primary.def("#111"))));
    }

    @Test
    void luvmlNamesStillMeanHtml() {
        assertEquals("<span>x</span>", luvml.o.HtmlRenderer.asString(span("x")));
        assertEquals("<meta content=\"5\" />", luvml.o.HtmlRenderer.asString(meta(content("5"))));
        assertEquals("<div><style>.card { color: red; }</style></div>", luvml.o.HtmlRenderer.asString(div(style(Cls.card.____(color(RED))))).replaceAll("\\s+", " "));
    }
}
