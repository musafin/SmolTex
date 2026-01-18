package Equation;

import SVG.SVG;
import SVG.SVGElements.SVGLine;

import java.util.Locale;

public class Factorial implements Equation {
    Equation eq;

    public Factorial(Equation eq) {
        this.eq = eq;
    }

    @Override
    public SVG render() {
        SVG eqSVG = eq.render();

        double eqWidth = eqSVG.getWidth();
        double eqHeight = eqSVG.getHeight();

        // Dimensions du "!" dessiné à la main
        double barHeight = 6;
        double pointSize = 1.5;
        double spacing = 2;

        // Position en haut à droite de l’équation
        double offsetX = eqWidth + 2;
        double offsetY = 2;

        // Trait vertical du !
        SVGLine line = new SVGLine(
            offsetX, offsetY,
            offsetX, offsetY + barHeight
        );

        // Point du !
        SVGLine point1 = new SVGLine(
            offsetX - pointSize, offsetY + barHeight + spacing,
            offsetX + pointSize, offsetY + barHeight + spacing
        );
        SVGLine point2 = new SVGLine(
            offsetX, offsetY + barHeight + spacing - pointSize,
            offsetX, offsetY + barHeight + spacing + pointSize
        );

        // Création du SVG final
        double totalWidth = offsetX + pointSize + 1;
        SVG out = new SVG(Math.max(totalWidth, eqWidth), eqHeight);
        out.addElements(eqSVG.getElements());
        out.addElement(line);
        out.addElement(point1);
        out.addElement(point2);

        return out;
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "<Factorial>%s!</Factorial>", eq.toString());
    }
}
