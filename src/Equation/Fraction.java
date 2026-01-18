package Equation;

import SVG.SVG;
import SVG.SVGElements.SVGLine;

import java.util.Locale;

import static java.lang.Double.max;

public class Fraction implements Equation {
    Equation eq1;
    Equation eq2;

    public Fraction(Equation eq1, Equation eq2){
        this.eq1 = eq1;
        this.eq2 = eq2;
    }

    @Override
    public SVG render() {
        SVG svg1 = eq1.render();
        SVG svg2 = eq2.render();

        double newWidth = max(svg1.getWidth(), svg2.getWidth());
        double newHeight = svg1.getHeight() + svg2.getHeight()+10;

        svg1.center(newWidth, svg1.getHeight());
        svg2.center(newWidth, svg2.getHeight());

        svg2.moveTo(0, svg1.getHeight()+10);

        SVG out = new SVG(newWidth, newHeight);
        out.addElements(svg1.getElements());
        out.addElements(svg2.getElements());
        out.addElement(new SVGLine(0, svg1.getHeight()+5, newWidth, svg1.getHeight()+5));

        return out;
    }


    public String toString(){
        return String.format(Locale.US, "<Fraction>%s/%s</Fraction>", eq1.toString(), eq2.toString());
    }
}
