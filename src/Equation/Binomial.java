package Equation;

import SVG.SVG;
import SVG.SVGElements.SVGPath;

public class Binomial implements Equation {

    private final Equation top;
    private final Equation bottom;

    public Binomial(Equation top, Equation bottom) {
        this.top = top;
        this.bottom = bottom;
    }

    @Override
    public SVG render() {
        SVG topSVG = top.render();
        SVG bottomSVG = bottom.render();

        double innerWidth = Math.max(topSVG.getWidth(), bottomSVG.getWidth());
        double innerHeight = topSVG.getHeight() + bottomSVG.getHeight() + 10;

        topSVG.center(innerWidth, topSVG.getHeight());
        bottomSVG.center(innerWidth, bottomSVG.getHeight());

        bottomSVG.moveTo(0, topSVG.getHeight() + 10);

        double totalWidth = innerWidth + 20;
        double totalHeight = innerHeight;

        SVG out = new SVG(totalWidth, totalHeight);

        out.addElements(topSVG.getElements());
        out.addElements(bottomSVG.getElements());

        // Parenthèse gauche simple en V
        String leftPathData = String.format("M10,5 L5,%.2f L10,%.2f", totalHeight / 2, totalHeight - 5);
        SVGPath leftParen = new SVGPath(leftPathData);

        // Parenthèse droite miroir simple
        String rightPathData = String.format("M%.2f,5 L%.2f,%.2f L%.2f,%.2f",
                totalWidth - 10, totalWidth - 5, totalHeight / 2, totalWidth - 10, totalHeight - 5);
        SVGPath rightParen = new SVGPath(rightPathData);

        out.addElement(leftParen);
        out.addElement(rightParen);

        return out;
    }

    @Override
    public String toString() {
        return "(" + top.toString() + " \\choose " + bottom.toString() + ")";
    }
}
