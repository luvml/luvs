# luvs complete example

A small application using luvs and luvml together: one file with the class names, the variables, the stylesheet and the page. The rest of the language is in the [tutorial](luvs_tutorial.md). Put the file in a named package: Java cannot `import static` from the default package, so `import static app.TodoApp.Cls.*;` needs `package app;`.

```java
package app;

import static luvml.E.*;
import static luvml.A.*;
import static luvml.Frags.*;
import static luvml.D.*;
import static luvs.P.*;
import static luvs.V.*;
import static luvs.HtmlTag.*;
import static luvs.CssRules.*;
import static app.TodoApp.Cls.*;
import static app.TodoApp.Theme.*;
import static luvs.CssProp.*;
import luvs.*;
import luvml.o.HtmlRenderer;

public class TodoApp {
    enum Cls implements CssClass { app, todo_list, todo_item, completed, add_btn }
    enum Theme implements CssVariable { bg_color, accent }

    static CssRules styles() {
        return rules(
            $root.____(bg_color.def("#f5f5f5"), accent.def("#4a90d9")),
            $all.____(margin(ZERO), padding(ZERO), box_sizing(BORDER_BOX)),
            body.____(font_family("system-ui", "sans-serif"), background_color(bg_color.ref())),
            app.____(max_width(px(600)), margin(rem(2), AUTO)),
            todo_list.____(display(FLEX), flex_direction(COLUMN), gap(rem(0.5))),
            todo_item.____(padding(rem(1)), background(WHITE), border_radius(px(8)), transition(TRANSFORM, s(0.2))),
            todo_item.hover().____(transform(translateY(px(-2)))),
            completed.____(opacity(0.6), text_decoration("line-through")),
            add_btn.____(background(accent.ref()), color(WHITE), border("none"), cursor(POINTER)),
            add_btn.disabled().____(opacity(0.5), cursor(NOT_ALLOWED))
        );
    }

    public static void main(String[] args) {
        var page = frags(html5(),
            html(
                head(meta(charset("UTF-8")), title("Todo App"), style(styles())),
                body(
                    div(class_(app),
                        h1("My Todos"),
                        div(class_(todo_list),
                            div(class_(todo_item), "Learn luvs"),
                            div(class_(todo_item, completed), "Set up project")),
                        button(class_(add_btn), "Add Todo")))));
        System.out.println(HtmlRenderer.asFormattedString(page));
    }
}
```

Key points: CSS variables in `:root`, a universal reset with `$all`, enum class names (compile-time safe, IDE navigation), pseudo-classes (`.hover()`, `.disabled()`), and the doctype as a node (`html5()`) rather than a printed string. The constant `todo_list` is the class `todo-list`, in the stylesheet and in the page alike.
