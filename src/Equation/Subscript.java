package Equation;

import SVG.SVG;

import static java.lang.Double.max;

public class Subscript implements Equation {
    private final Equation base;
    private final Equation sub;

    public Subscript(Equation base, Equation sub) {
        this.base = base;
        this.sub = sub;
    }

    @Override
    public SVG render() {
        SVG baseSVG = base.render();
        SVG subSVG = sub.render();

        // Réduire la taille du subscript (indice)
        subSVG.scaleOf(0.5, 0.5);

        // Nouvelle largeur et hauteur
        double width = baseSVG.getWidth() + subSVG.getWidth() * 0.6; // un peu moins que la largeur totale pour chevauchement
        double height = baseSVG.getHeight() + subSVG.getHeight() * 0.6; // hauteur totale augmentée pour l'indice en bas

        // Centre la base
        baseSVG.center(baseSVG.getWidth(), baseSVG.getHeight());

        // Place subscript en bas à droite, décalé un peu à droite et vers le bas
        double subX = baseSVG.getWidth();
        double subY = baseSVG.getHeight() - subSVG.getHeight() * 0.3;

        subSVG.moveTo(subX, subY);

        SVG out = new SVG(width, height);
        out.addElements(baseSVG.getElements());
        out.addElements(subSVG.getElements());

        return out;
    }

    @Override
    public String toString() {
        return String.format("<Subscript>%s_%s</Subscript>", base.toString(), sub.toString());
    }
}
