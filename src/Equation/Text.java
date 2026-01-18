package Equation;

import SVG.SVG;
import Font.Fonts;

import java.util.Locale;
// import SVG.SVGElements.SVGText;

public class Text implements Equation{
    String text;
    Fonts fontName;

    public Text(String text, Fonts fontName){
        this.text = text;
        this.fontName = fontName;
    }

    public Text(String text){
        this(text, Fonts.Normal);
    }

    /*public Pair<Integer, Integer> getTextSize(){
        FontName customFontName = Font.createFont(Font.TRUETYPE_FONT, new File("cmunci.ttf"))
                .deriveFont(32f);  // taille en pt

        // Contexte de rendu (simulateur, sans dessin réel)
        FontRenderContext frc = new FontRenderContext(null, true, true);

        // La chaîne à mesurer
        String text = "Bonjour SVG !";

        // Mesure
        TextLayout layout = new TextLayout(text, customFontName, frc);

        float width = layout.getBounds().width;
        float height = layout.getBounds().height;

        System.out.println("Largeur: " + width);
        System.out.println("Hauteur: " + height);

        return new Pair(width, height);

    }*/
    @Override
    public SVG render() {
		SVG svg = new SVG(0, this.fontName.getFontData().getFontSize());
		for (int i = 0; i < this.text.length(); i++) {
			char c = this.text.charAt(i);
			Equation a = new Character(String.valueOf(c), this.fontName);
			SVG svg_a = a.render();
			System.out.println(svg.getWidth());
			svg_a.moveTo(svg.getWidth(), 0);
			svg.addElements(svg_a.getCopyElements());
			svg.setWidth(svg.getWidth() + svg_a.getWidth());
		}
        return svg;
    }


	public String toString(){
		return String.format(Locale.US, "<Text>%s</Text>", this.text);
	}

}