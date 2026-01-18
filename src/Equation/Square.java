package Equation;

import SVG.SVG;
import SVG.SVGElements.SVGLine;

public class Square implements Equation {
	private final double width;
	private final double height;

	public Square(double width, double height){
		this.width = width;
		this.height = height;
	}

	@Override
	public SVG render() {
		// TODO: pour le moment c'est une croix
		SVG out = new SVG(width, height);
		out.addElement(new SVGLine(0, 0, width, height));
		out.addElement(new SVGLine(0, height, width, 0));
		return out;
	}

	public String toString(){
		return "<Square/>";
	}
}
