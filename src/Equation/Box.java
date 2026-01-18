package Equation;

import SVG.SVG;
import SVG.SVGElements.SVGLine;

import java.util.Locale;

public class Box implements Equation{

	Equation eq1;

	public Box(Equation eq1){
		this.eq1 = eq1;
	}

	@Override
	public SVG render() {
		SVG svg = eq1.render();

		double width = svg.getWidth();
		double height = svg.getHeight();
		svg.addElement(new SVGLine(0, height, width, height));
		svg.addElement(new SVGLine(width, 0, width, height));
		svg.addElement(new SVGLine(0, 0, 0, height));
		svg.addElement(new SVGLine(0, 0, width, 0));

		return svg;
	}

	public String toString(){
		return String.format(Locale.US, "<Box>%s</Box>", eq1.toString());
	}
}
