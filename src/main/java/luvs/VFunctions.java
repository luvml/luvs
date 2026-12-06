package luvs;

import static luvs.CssText.*;

import luvs.values.*;

/**
 * Part of {@link V}, which inherits these: value functions under the names a model guesses, hex("#222"), var(primary),
 * repeat(3, fr(1)), span(2), shadow(..), and the CSS function names with _ for - (linear_gradient, cubic_bezier).
 * Use them as V's: import static luvs.V.*.
 */
public abstract class VFunctions implements CssPropNames {
    VFunctions() {}

    /** A hex colour: hex("#0d6efd") or hex("0d6efd") is #0d6efd. */
    public static String hex(String digits) {
        var d = digits.startsWith("#") ? digits.substring(1) : digits;
        if (!d.matches("[0-9a-fA-F]{3}|[0-9a-fA-F]{4}|[0-9a-fA-F]{6}|[0-9a-fA-F]{8}")) throw new IllegalArgumentException("hex(\"" + digits + "\"): not a hex colour");
        return "#" + d;
    }

    public static String var(CssVariable variable) { return variable.ref(); }
    public static String var(CssVariable variable, CharSequence fallback) { return variable.ref(str(fallback)); }

    /** calc(percent(100).minus(rem(2))): the expression is already a calc(..). */
    public static CalcExpression calc(CalcExpression expression) { return expression; }

    public static String repeat(int count, CharSequence... tracks) { return "repeat(" + count + ", " + spaced(tracks) + ")"; }
    public static String repeat(CharSequence count, CharSequence... tracks) { return "repeat(" + str(count) + ", " + spaced(tracks) + ")"; }
    public static String minmax(CharSequence min, CharSequence max) { return "minmax(" + str(min) + ", " + str(max) + ")"; }

    /** grid_column(span(2)) is grid-column: span 2. */
    public static String span(int tracks) { return "span " + tracks; }

    public static String shadow(CharSequence offsetX, CharSequence offsetY, CharSequence color) { return spaced(offsetX, offsetY, color); }
    public static String shadow(CharSequence offsetX, CharSequence offsetY, CharSequence blur, CharSequence color) { return spaced(offsetX, offsetY, blur, color); }
    public static String shadow(CharSequence offsetX, CharSequence offsetY, CharSequence blur, CharSequence spread, CharSequence color) {
        return spaced(offsetX, offsetY, blur, spread, color);
    }

    public static String shadow(Number zeroX, CharSequence offsetY, CharSequence color) { return shadow(zeroLength("shadow", zeroX), offsetY, color); }
    public static String shadow(Number zeroX, CharSequence offsetY, CharSequence blur, CharSequence color) { return shadow(zeroLength("shadow", zeroX), offsetY, blur, color); }
    public static String shadow(Number zeroX, CharSequence offsetY, CharSequence blur, CharSequence spread, CharSequence color) {
        return shadow(zeroLength("shadow", zeroX), offsetY, blur, spread, color);
    }

    public static Transform translate_x(CharSequence x) { return V.translateX(x); }
    public static Transform translate_y(CharSequence y) { return V.translateY(y); }
    public static Transform translate_z(CharSequence z) { return V.translateZ(z); }
    public static Transform rotate_x(CharSequence angle) { return V.rotateX(angle); }
    public static Transform rotate_y(CharSequence angle) { return V.rotateY(angle); }
    public static Transform rotate_z(CharSequence angle) { return V.rotateZ(angle); }
    public static Transform scale_x(Number factor) { return V.scaleX(factor); }
    public static Transform scale_y(Number factor) { return V.scaleY(factor); }
    public static Transform skew_x(CharSequence angle) { return V.skewX(angle); }
    public static Transform skew_y(CharSequence angle) { return V.skewY(angle); }

    public static String linear_gradient(CharSequence... angleAndStops) { return "linear-gradient(" + commas(angleAndStops) + ")"; }
    public static String radial_gradient(CharSequence... stops) { return "radial-gradient(" + commas(stops) + ")"; }
    public static String conic_gradient(CharSequence... stops) { return "conic-gradient(" + commas(stops) + ")"; }
    public static String repeating_linear_gradient(CharSequence... angleAndStops) { return "repeating-linear-gradient(" + commas(angleAndStops) + ")"; }
    public static String repeating_radial_gradient(CharSequence... stops) { return "repeating-radial-gradient(" + commas(stops) + ")"; }
    public static String repeatingLinearGradient(CharSequence... angleAndStops) { return repeating_linear_gradient(angleAndStops); }
    public static String repeatingRadialGradient(CharSequence... stops) { return repeating_radial_gradient(stops); }

    public static String color_mix(String colorSpace, CharSequence color1, CharSequence color2) { return V.colorMix(colorSpace, color1, color2); }
    public static String color_mix(String colorSpace, CharSequence color1, CharSequence percentage1, CharSequence color2) {
        return V.colorMix(colorSpace, color1, percentage1, color2);
    }

    public static Filter drop_shadow(CharSequence offsetX, CharSequence offsetY, CharSequence blur, CharSequence color) { return V.dropShadow(offsetX, offsetY, blur, color); }
    public static Filter hue_rotate(CharSequence angle) { return V.hueRotate(angle); }

    public static String cubic_bezier(Number x1, Number y1, Number x2, Number y2) {
        return "cubic-bezier(" + number(x1) + ", " + number(y1) + ", " + number(x2) + ", " + number(y2) + ")";
    }
    public static String cubicBezier(Number x1, Number y1, Number x2, Number y2) { return cubic_bezier(x1, y1, x2, y2); }
    public static String steps(int count) { return "steps(" + count + ")"; }
    public static String steps(int count, String position) { return "steps(" + count + ", " + position + ")"; }

    /** background_image(url("/img/hero.jpg")) is url("/img/hero.jpg"). */
    public static String url(CharSequence address) { return "url(\"" + str(address) + "\")"; }
}
