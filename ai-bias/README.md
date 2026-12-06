# Measuring what a model guesses (CSS)

`../luvml/ai-expectations.md` (in the luvml repository) sets the goal: an API a model can write by pure guess. luvml measures its HTML side in `luvml/ai-bias/`; this folder does the same for luvs.

- `tasks.txt`: 50 CSS snippets, everyday CSS plus the gaps known before the measurement. `tasks2.txt`: 30 more, held out, to check that a fix generalises beyond the cases it was made from.
- `Grader.java`: compiles each answer against a build, under the tutorial's whole import block (luvs and luvml's `E`, `A`, `Frags`), drops the ones javac refuses with its message, renders the rest and compares the CSS normalised (whitespace and space around punctuation, `'` as `"`, hex in lower case and six digits, `white`/`black` as hex, `0px` as `0`, `.5` as `0.5`, `1.0` as `1`). Classes (`.card`), custom properties (`--main-color`) and `@keyframes` names in the tasks are declared for the answers, as constants of a `CssClass` enum, a `CssVariable` enum and `Keyframes` variables.
- `answers/`: the answers of each run, `min*` with the minimal prompt and `tut*` with the tutorial; 1 and 2 were written against luvs 2.5, 3 and 4 against 2.6.

## Run it

1. Give a small fast model, several runs at once, one of two prompts, and ask for one luvs expression per snippet of both task files, written to a file as `NN: <expression>` per line, with no other file read and nothing compiled:
   - **minimal:** "luvs is a Java DSL for CSS. Properties are static methods in `luvs.P`, named like the CSS property in snake_case (`font_size(..)`); values are static methods and constants in `luvs.V` (`px(16)`, `rem(1.5)`, `RED`, `AUTO`); tag selectors are constants in `luvs.HtmlTag` (`div`, `a`, and `$root` for `:root`). A selector takes its declarations with `____(...)`: `card.____(padding(px(16)), color(RED))` renders `.card { padding: 16px; color: red; }`. The Java file has `import static luvs.P.*; import static luvs.V.*; import static luvs.HtmlTag.*; import static luvs.CssRules.*; import static luvs.CssProp.*; import static luvs.MQ.*; import static luvs.Selector.*; import static luvs.Keyframes.*; import luvs.*; import luvs.values.*;` and, because it also builds HTML, `import static luvml.E.*; import static luvml.A.*;`."
   - **tutorial:** "luvs is a Java DSL for CSS. Read `luvs_tutorial.md` first; it is the only documentation you may read (do not follow its links to other files). ... The Java file has the tutorial's complete import block, plus `import static luvs.Keyframes.*; import luvs.values.*;`."
   - both then: "Every CSS class in the snippets (`.card`) is a constant of an enum that implements `luvs.CssClass`, and every custom property (`--main-color`) a constant of an enum that implements `luvs.CssVariable`, with underscores for hyphens (`main_color`). Both enums exist and are statically imported, so write their constants bare."
2. Build luvs (`mvn install`), then from this folder:

       java -cp "../target/classes;<luvml jar>;<luvx-base jar>;<luvx-char_sequence jar>" Grader.java tasks.txt answers/min1-tasks.txt answers/tut1-tasks.txt ...

   (`;` on Windows, `:` elsewhere; luvml 2.7, luvx-base 2.7, luvx-char_sequence 2.5.) It prints the score per answer file, every miss (COMPILE with javac's message, WRONG CSS with what was written, THROWS) and, for several files, a table of the misses per task.

A miss several runs share is an entry for `ai-expectations.md`: change the API to meet it, or teach it in the tutorial, then measure again with fresh runs.

## Results

2026-12-06, Claude Haiku, two runs per prompt. "2.6" is luvs 2.6 with luvml 2.7 (which writes a class constant in `class_(..)` as luvs does).

The same answers (runs 1 and 2), graded against luvs 2.5 and then 2.6:

- minimal prompt: 14 and 10 of 50 became 44 and 43; held out, 5 and 4 of 30 became 29 and 29
- tutorial: 36 and 36 of 50 became 48 and 50; held out, 18 and 15 of 30 became 30 and 30

Fresh runs written for 2.6 and its tutorial (runs 3 and 4), graded against 2.6:

- minimal prompt: 39 and 43 of 50; held out, 26 and 28 of 30
- tutorial: 50 and 50 of 50; held out, 30 and 30 of 30

`results/` holds the grader's whole output for every run against 2.5 and against 2.6. Most of what the minimal-prompt runs still miss is not a name: `child(li)` where the CSS has a descendant, or a variable called like a method (`primary(hex(..))`).

In 2.5 three answers compiled and wrote wrong CSS: `font_weight(600)` wrote `font-weight: 6`, `transition(BACKGROUND_COLOR, s(0.2), EASE, TRANSFORM, s(0.2), EASE)` wrote `background-color 0.2s, ease transform, 0.2s ease`, and `btn_primary` for `.btn-primary` wrote `.btn_primary`. All three are fixed (a `_` in a class constant is a `-`, a double `__` stays).

What is left: `content("")` (the luvml `meta` attribute; the CSS property is `content_`), ids (`selector("#app")`), and the universal selector written `ALL` or `ANY` instead of `$all` when the model has not read the tutorial.
