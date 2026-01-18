package Equation;

import SVG.SVG;
import SVG.SVGElements.SVGLine;

import java.util.Locale;

public class Sqrt implements Equation {
    Equation eq;

    public Sqrt(Equation eq){
        this.eq = eq;
    }

    @Override
    public SVG render() {
        SVG innerSVG = eq.render();

        double innerWidth = innerSVG.getWidth();
        double innerHeight = innerSVG.getHeight();

        double padding = 5;
        double rootExtra = 10; // largeur du symbole racine

        // Création de lignes pour dessiner le symbole de racine carrée (comme un check "✓" penché)
        SVGLine line1 = new SVGLine(padding, innerHeight * 0.4, padding + 3, innerHeight);
        SVGLine line2 = new SVGLine(padding + 3, innerHeight, padding + 6, innerHeight * 0.6);
        SVGLine line3 = new SVGLine(padding + 6, innerHeight * 0.6, padding + rootExtra, 0);

        // Ligne horizontale au-dessus de l'équation
        SVGLine topLine = new SVGLine(padding + rootExtra, 0, padding + rootExtra + innerWidth, 0);

        // Décalage de l'équation
        innerSVG.moveTo(padding + rootExtra, 0);

        // Création du SVG final
        SVG out = new SVG(padding + rootExtra + innerWidth, innerHeight);
        out.addElement(line1);
        out.addElement(line2);
        out.addElement(line3);
        out.addElement(topLine);
        out.addElements(innerSVG.getElements());

        return out;
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "<Sqrt>%s</Sqrt>", eq.toString());
    }
}
