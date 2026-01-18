package Equation;

import SVG.SVG;

import java.util.Locale;

public class Exp implements Equation {
    Equation base;
    Equation exponent;

    public Exp(Equation base, Equation exponent) {
        this.base = base;
        this.exponent = exponent;
    }

    @Override
    public SVG render() {
        SVG baseSVG = base.render();
        SVG expSVG = exponent.render();

        // Réduction de l'exposant
        expSVG.scaleOf(0.5, 0.5);

        double baseWidth = baseSVG.getWidth();
        double baseHeight = baseSVG.getHeight();
        double expWidth = expSVG.getWidth();
        double expHeight = expSVG.getHeight();

        // Positionner l'exposant en haut à droite
        expSVG.moveTo(baseWidth, -expHeight / 2);

        double totalWidth = baseWidth + expWidth;
        double totalHeight = Math.max(baseHeight, expHeight / 2 + baseHeight);

        SVG out = new SVG(totalWidth, totalHeight);
        out.addElements(baseSVG.getElements());
        out.addElements(expSVG.getElements());

        return out;
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "<Exp base=\"%s\" exp=\"%s\"/>", base.toString(), exponent.toString());
    }
}
