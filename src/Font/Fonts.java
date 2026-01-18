package Font;

import java.util.Map;

public enum Fonts {
	// La fontSize je l'obtient avec fontforge en mesurant la hauteur en pixel d'un truc
	Normal(new FontData("Normal", Fonts.class.getClassLoader().getResourceAsStream("fonts/fontPath/cmunci.csv"), (double) 1638/10)),
	Symbols(new FontData("Symbols", Fonts.class.getClassLoader().getResourceAsStream("fonts/fontPath/STIXTwoMath-Regular.csv"), (double) 762/10));
	//Normal(new FontData("Normal", "ressources/fonts/base64/cmunci.ttf.base64", "ressources/fonts/letterSize/cmunci.svg"));
	// Text("ressources/fonts/cmunrm.ttf.base64");

	private final FontData fontData;

	Fonts(FontData fontData) {
		this.fontData = fontData;
	}

	public FontData getFontData() {
		return fontData;
	}

	public String getName() {
		return fontData.getName();
	}

	static final Map<String, String> unicodeToTextNameDict = Map.ofEntries(
			Map.entry("!", "exclam"),
			Map.entry("b", "b"),
			Map.entry("c", "c")
	);


	static public String unicodeToTextName(String unicode){
		String textName = unicodeToTextNameDict.get(unicode);

		return textName == null ? unicode : textName;
	}
}
