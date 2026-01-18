package Equation;

import Font.Fonts;
import SVG.SVG;
import SVG.SVGElements.SVGPath;

import java.util.Locale;

public class Character implements Equation{
	String s;
	Fonts fontName;

	public Character(String s, Fonts fontName){
		this.fontName = fontName;
		this.s = Fonts.unicodeToTextName(s);
	}

	@Override
	public SVG render() {
		String getFontPath = fontName.getFontData().getFontPath(this.s);
		if (getFontPath == null){
			System.out.printf("No element for %s\n", this.s);
			return new SVG();
		}
		SVGPath svgPath = new SVGPath(getFontPath);
		// svgPath.resize(1, 1);
		// svgPath.scaleOf((fontHeight) /this.fontName.getFontData().getFontLetterSize(this.s), -(fontHeight) /this.fontName.getFontData().getFontLetterSize(this.s));
		svgPath.scaleOf(0.1, -0.1);
		svgPath.moveTo(0, this.fontName.getFontData().getFontSize());
		return new SVG(svgPath, (double) this.fontName.getFontData().getFontLetterSize(this.s) /10, this.fontName.getFontData().getFontSize());
	}

	@Override
	public String toString(){
		return String.format(Locale.US, "<Character: '%s' />", this.s);
	}
}
