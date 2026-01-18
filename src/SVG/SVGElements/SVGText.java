// TODO: enlever ce fichier

// package SVG.SVGElements;
// 
// public class SVGText implements SVGElements{
// 	private double x;
// 	private double y;
// 	private final String text;
// 	private final String fontName;
// 	private final double fontHeight;
// 
// 	public SVGText(double x, double y, String text, String fontName, double fontHeight){
// 		this.x = x;
// 		this.y = y;
// 		this.text = text;
// 		this.fontName = fontName;
// 		this.fontHeight = fontHeight;
// 	};
// 
// 
// 	@Override
// 	public String toString(){
// 		// Le 14 est un magic number pour la font de base et 24 pour la font Normal
// 		return String.format("<text x=\"%f\" y=\"%f\" class=\"%s\">%s</text>", this.x, this.y+fontHeight, this.fontName, this.text);
// 	}
// 
// 	@Override
// 	public void moveTo(double dx, double dy) {
// 		this.x += dx;
// 		this.y += dy;
// 	}
// }
