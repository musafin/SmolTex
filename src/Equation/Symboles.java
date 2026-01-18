package Equation;

import Font.Fonts;
import SVG.SVG;

import java.util.HashMap;
import java.util.Map;

public class Symboles implements Equation {
	String symbole;
	static public Map<String, String> corespondingSymbolTable = Map.of(
			"Somme", "&#x1d6f4;",
			"Produit", "&#x1d6f1;",
			"Pi", "&#x1d70b;",
			"Integrale", "&#x222b;"
	);
	// C'est ceux qui sont dans le svg, et on trouve le caractere corespondant via fontforge

	public Symboles(String symbole){
		this.symbole = symbole;
	}

	public String getCorespondigSymbol(){
		String correspondingSymbol = corespondingSymbolTable.get(this.symbole);
		if(correspondingSymbol == null){
			return "?";
		}
		return correspondingSymbol;
	}

	@Override
	public SVG render() {
		Character character = new Character(getCorespondigSymbol(), Fonts.Symbols);
		return character.render();
	}
}
