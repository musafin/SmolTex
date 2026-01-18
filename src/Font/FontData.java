package Font;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;


// TODO: Faire une meilleure doc
// Mais en gros, on prend la font en ttf. On la passe en svg avec https://cloudconvert.com/ttf-to-svg qu'on met dans le fichier ressources/fonts/letterSize
// On a donc Map<Char, Int> letterSize, qui prend l'unicode et renvoie la largeur d'un pixel
// On fait un style au svg avec font-face src un base64, Et on fait que le SVG soit un Text (SVGText)
public class FontData {
	private final String name;
	private int unitsPerEm;
	private int defaultLetterSize;
	// TODO: font height
	private Map<Character, Integer> letterSize;

	// Path ressources
	private String base64Path = "";
	private final InputStream is;
	private String fontPath = "";

	private Map<String, Integer> mapFontLetterSize = new HashMap<>();
	private Map<String, String> mapFontPath = new HashMap<>();
	private double fontSize;

	/*public FontData(String name, String base64Path, String svgPath) {
		this.name = name;
		this.base64Path = base64Path;
		this.svgPath = svgPath;
		this.defaultLetterSize = 100;  // Eviter tout problème si ce n'est pas défini au debut (ou juste pas reconnu)
		loadLetterSize();
	}*/

	public double getFontSize() {
		return fontSize;
	}

	public FontData(String name, InputStream resourceAsStream, double fontSize){
		this.name = name;
		this.is = resourceAsStream;
		this.fontSize = fontSize;
		try {
			loadCSV();
		} catch (IOException e) {
			throw new RuntimeException(e);
		}
	}

	public void loadCSV() throws IOException {
		// Lire le contenu du fichier SVG
		try (is) {
			if (is == null) {
				throw new FileNotFoundException("Fichier de police introuvable");
			}

			List<String> lines = new BufferedReader(new InputStreamReader(is))
					.lines()
					.collect(Collectors.toList());

			// Expression régulière pour extraire le glyph-name, horiz-adv-x et d
			Pattern pattern = Pattern.compile("^<(.+)>\\|([^|]+)\\|(.+)");

			// Parcourir toutes les correspondances
			for (String line : lines) {
				Matcher matcher = pattern.matcher(line.trim());

				if (matcher.matches()) {
					String glyphName = matcher.group(1);
					int letterSize = Integer.parseInt(matcher.group(2));
					String path = matcher.group(3);

					// System.out.printf("%s, %d, %s; \n", glyphName, letterSize, path);

					this.mapFontLetterSize.put(glyphName, letterSize);
					this.mapFontPath.put(glyphName, path);
				}
			}

			// Ajouter les données dans les maps
			// mapFontLetterSize.put(glyphName.charAt(0), letterSize);  // Stocke la taille du glyph
			// 	mapFontPath.put(glyphName.charAt(0), path);  // Stocke le path du glyph
			// utilise `lines` ici
		} catch (IOException e) {
			e.printStackTrace();
		}



	}

	public int getFontLetterSize(String letter){
		return this.mapFontLetterSize.get(letter);
	}

	public String getFontPath(String letter){
		return this.mapFontPath.get(letter);
	}

	public String getName(){
		return name;
	}

	/*
	public void lineMatcher(String line){
		// TODO: faire le pattern matchin pour le missing-glyph
		Pattern fontAttribute = Pattern.compile("<font.*?horiz-adv-x=\"(\\d+)\".*?");  // defaultLetterSize
		Pattern fontFaceAttribute = Pattern.compile("units-per-em=\"(\\d+)\"");  // UnitPerEm
		Pattern charUnicodeWithHoriz = Pattern.compile("unicode=\"(.)\".*?horiz-adv-x=\"(\\d+)\"");
		Pattern charUnicodeWithoutHoriz = Pattern.compile("unicode=\"(.)\"");

		Matcher fontAttributeMatcher = fontAttribute.matcher(line);

		if(fontAttributeMatcher.find()){
			this.defaultLetterSize = Integer.parseInt(fontAttributeMatcher.group(1));
			return;
		}

		Matcher fontFaceAttributeMatcher = fontFaceAttribute.matcher(line);

		if(fontFaceAttributeMatcher.find()){
			this.unitsPerEm = Integer.parseInt(fontFaceAttributeMatcher.group(1));
			return;
		}

		Matcher charMatcher = charUnicodeWithHoriz.matcher(line);

		if (charMatcher.find()) {
			char c = charMatcher.group(1).charAt(0);
			int width = Integer.parseInt(charMatcher.group(2));
			this.letterSize.put(c, width);
			return;
		}

		Matcher charMatcherWithoutHoriz = charUnicodeWithoutHoriz.matcher(line);

		if (charMatcherWithoutHoriz.find()) {
			char c = charMatcherWithoutHoriz.group(1).charAt(0);
			this.letterSize.put(c, this.defaultLetterSize);
		}
	}

	public void loadLetterSize(){
		this.letterSize = new HashMap<>();

		try (BufferedReader reader = new BufferedReader(new FileReader(svgPath))) {
			String line;
			while ((line = reader.readLine()) != null) {
				lineMatcher(line);
			}
		} catch (IOException e) {
			throw new RuntimeException("Erreur lors de la lecture du SVG : " + svgPath, e);
		}
	}

	public void printLetterSize(){
		for (Map.Entry<Character, Integer> entry : this.letterSize.entrySet()) {
			Character key = entry.getKey();
			Integer val = entry.getValue();

			System.out.printf("key: %s, value %d\n", key, val);
		}
	}

	public String toString(){
		return String.format("""
				@font-face {
					font-family: '%s';
					src: url('data:font/ttf;base64,%s') format('truetype');
				}
				
				.%s {
					font-family: '%s';
					font-size: 16px;
					fill: #000;
				}""", this.name, getBase64(), this.name, this.name);
	};

	public String getBase64(){
		try {
			return Files.readString(Paths.get(base64Path)).strip();
		} catch (IOException e) {
			throw new RuntimeException("Erreur lors de la lecture de la police : " + base64Path, e);
		}
	}

	public double getFontWidth(String str){
		// Font size à 16 pour le moment
		// 16 px ↔ 1em ←unitsByEm→ unitsByEm (2048 ds mon exemple)
		// la width est en px, et la letter size est en units dc c'est du letterSize * fontsize(16) / unitsByEm
		double width = 0;
		for(int i = 0; i < str.length(); i++) {
			char c = str.charAt(i);
			Integer value = letterSize.get(c);
			if(value != null){
				width += (double) (value * 16) / this.unitsPerEm;
			} else {
				System.out.printf("Valeur %s non trouvé\n", c);
			}
		}
		System.out.println(unitsPerEm);
		return width;
	}

	public double getFontHeight(){
		// TODO: essayer de capter ça, je pense c'est la font size
		if (Objects.equals(this.name, "Normal")) {
			return 16;
		}
		return 1000;
	}

	public String getName(){
		return name;
	}*/
}
