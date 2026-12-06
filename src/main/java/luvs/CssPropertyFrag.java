package luvs;

import luvx.DelegatedCharSeq;

public sealed interface CssPropertyFrag extends DelegatedCharSeq permits CssProperty, CssPropertyFrags {

    /** display(NONE).important() is display: none !important; on a group of properties, each of them. */
    default CssPropertyFrag important() {
        return switch (this) {
            case CssProperty p -> new CssProperty(p.getName(), P.important(p.getValue()));
            case CssPropertyFrags f -> new CssPropertyFrags().____(f.flattened().stream().map(p -> p.important()).toArray(CssPropertyFrag[]::new));
        };
    }

    /** As media features: media(min_width(px(768)).and(max_width(px(1024))), ...) is @media (min-width: 768px) and (max-width: 1024px). */
    default MediaCondition and(CssPropertyFrag feature) {
        return MediaCondition.of(this).and(feature);
    }
}
