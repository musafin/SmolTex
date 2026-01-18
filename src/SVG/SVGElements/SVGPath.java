package SVG.SVGElements;

import java.util.*;

// Je me base pour la plupart des mouvements à ce fichier
// https://github.com/Yqnn/svg-path-editor/blob/master/src/lib/svg.ts
// Et pour la doc global
// https://developer.mozilla.org/en-US/docs/Web/SVG/Tutorials/SVG_from_scratch/Paths
public class SVGPath implements SVGElements {
	public static class SvgCommand {
		public final String type;
		public List<Double> params;

		public SvgCommand(String type) {
			this.type = type;
			this.params = new ArrayList<>();
		}

		public SvgCommand(String type, List<Double> params) {
			this.type = type;
			this.params = params;
		}

		public boolean isRelative(){
			return !this.type.toUpperCase().equals(this.type);
		}


		public String toString() {
			StringBuilder sb = new StringBuilder();

			for (Double num : params) {
				sb.append(SVGPath.formatNumber(num)).append(" ");
			}

			return type + " " + sb.toString().trim();
		}

		public void add(Double d){
			this.params.add(d);
		}

		public void defaultMoveTo(double dx, double dy) {
			if (!isRelative()) {
				for(int i=0; i<this.params.size(); i++){
					this.params.set(i, this.params.get(i) + (i%2 == 0 ? dx : dy));

				}
			}
		}

		public void defaultScale(double kx, double ky) {
			for(int i=0; i<this.params.size(); i++){
				this.params.set(i, this.params.get(i) * (i%2 == 0 ? kx : ky));
			}
		}


		public void scaleOf(double kx, double ky){
			switch (this.type.toLowerCase()){
				case "m": // MoveTo
					defaultScale(kx, ky);
					break;
				case "l": // LineTo
					defaultScale(kx, ky);
					break;
				case "h": // HorizontalLineTo
					this.params.set(0, this.params.get(0)*kx);
					break;
				case "v": // VerticalLineTo
					this.params.set(0, this.params.get(0)*ky);
					break;
				case "z": // ClosePath
					break;
				case "c": // CurveTo
					defaultScale(kx, ky);
					break;
				case "s": // SmoothCurveTo
					defaultScale(kx, ky);
					break;
				case "q": // QuadraticBezierCurveTo
					defaultScale(kx, ky);
					break;
				case "t": // SmoothQuadraticBezierCurveTo
					defaultScale(kx, ky);
					break;
				case "a": // EllipticalArcTo
					double a = this.params.get(0);
					double b = this.params.get(1);
					double angle = Math.PI * this.params.get(2) / 180.0;
					double cos = Math.cos(angle);
					double sin = Math.sin(angle);
					double A = b * b * ky * ky * cos * cos + a * a * ky * ky * sin * sin;
					double B = 2 * kx * ky * cos * sin * (b * b  - a * a );
					double C = a * a * kx * kx * cos * cos + b * b * kx * kx * sin * sin;
					double F = -(a * a * b * b * kx * kx * ky * ky);
					double det = B * B - 4 * A * C;
					double val1 = Math.sqrt((A - C) * (A - C) + B * B);

					// New rotation:
					this.params.set(2, B != 0 ? Math.atan((C - A - val1) / B) * 180 / Math.PI : (A < C ? 0 : 90));

					// New radius-x, radius-y
					if(det != 0) {
						this.params.set(0, -Math.sqrt(2 * det * F * ((A + C) + val1)) / det);
						this.params.set(1, -Math.sqrt(2 * det * F * ((A + C) - val1)) / det);
					}

					// New target
					this.params.set(5, this.params.get(5)*kx);
					this.params.set(6, this.params.get(6)*ky);

					// New sweep flag
					double val4 = this.params.get(4);
					this.params.set(6, this.params.get(6)*ky);
					this.params.set(4, kx * ky >= 0 ? val4 : 1 - val4);
					break;

				default:
					System.out.printf("%s n'est pas supporté", this.type);
					break;
			}
		}

		public void moveTo(double dx, double dy){
			switch (this.type.toLowerCase()){
				case "m": // MoveTo
					defaultMoveTo(dx, dy);
					break;
				case "l": // LineTo
					defaultMoveTo(dx, dy);
					break;
				case "h": // HorizontalLineTo
					// Les 2 versions marche, je car y'a qu'une seulle valeur qui est x
					// defaultMoveTo(dx, dy);
					if(!isRelative()){
						this.params.set(0, this.params.get(0)+dx);
					}
					break;
				case "v": // VerticalLineTo
					if(!isRelative()) {
						this.params.set(0, this.params.get(0) + dy);
					}
					break;
				case "z": // ClosePath
					break;
				case "c": // CurveTo
					defaultMoveTo(dx, dy);
					break;
				case "s": // SmoothCurveTo
					defaultMoveTo(dx, dy);
					break;
				case "q": // QuadraticBezierCurveTo
					defaultMoveTo(dx, dy);
					break;
				case "t": // SmoothQuadraticBezierCurveTo
					defaultMoveTo(dx, dy);
					break;
				case "a": // EllipticalArcTo
					if(!isRelative()) {
						this.params.set(5, this.params.get(5) + dx);
						this.params.set(6, this.params.get(6) + dy);
					}
					break;

				default:
					System.out.printf("%s n'est pas supporté", this.type);
					break;
			}
		}
	}

	public static List<SvgCommand> parsePath(String d) {
		List<SvgCommand> commands = new ArrayList<>();
		List<String> tokens = tokenize(d);

		for (String token : tokens) {
			if (token.matches("[A-Za-z]")) {
				commands.add(new SvgCommand(token));
			} else {
				commands.get(commands.size() - 1).add(Double.parseDouble(token));
			}
		}

		return commands;
	}

	// private String d; // La définition du chemin SVG
	private List<SvgCommand> svgCommandList; //= parsePath(this.d);

	public SVGPath(String d) {
		this.svgCommandList = parsePath(d);
	}

	public String getSVGPath(){
		return this.svgCommandList.toString();
	}

	public String getPathString(){
		StringBuilder stringBuilder = new StringBuilder();
		for (SvgCommand svgCommand: svgCommandList) {
			stringBuilder.append(String.format(Locale.US, "%s ", svgCommand.toString()));
		}
		return stringBuilder.toString();
	}

	@Override
	public String toString() {
		return String.format(Locale.US, "<path d=\"%s\" stroke=\"black\" fill=\"black\" />", getPathString());
	}

	@Override
	public void moveTo(double dx, double dy) {
		// Si la position initale n'est pas définie on se met en 0, 0
		if (!Objects.equals(this.svgCommandList.get(0).type, "M")){
			this.svgCommandList.add(0,new SvgCommand("M", Arrays.asList(0.0, 0.0)));
		}

		for(SvgCommand svgCommand : svgCommandList){
			svgCommand.moveTo(dx, dy);
		}
	}

	public void scaleOf(double kx, double ky){
		for(SvgCommand svgCommand : svgCommandList){
			svgCommand.scaleOf(kx, ky);
		}
	}

	// @Override
	// // TODO: Not working
	// public void OldmoveTo(double dx, double dy) {
	// 	this.d = transformPath(dx, dy, 1.0, 1.0);
	// }

	// public void Oldresize(double scaleX, double scaleY) {
	// 	this.d = transformPath(0.0, 0.0, scaleX, scaleY);
	// }

	/*
	public void moveTo(double dx, double dy) {
		this.d = transformPath(dx, dy, 1.0, 1.0);
	}

	public void resize(double scaleX, double scaleY) {
		this.d = transformPath(0.0, 0.0, scaleX, scaleY);
	}

	private String transformPath(double dx, double dy, double scaleX, double scaleY) {
		StringBuilder result = new StringBuilder();
		List<String> tokens = tokenize(this.d);
		String currentCommand = null;
		int expectedParams = 0;
		boolean isRelative = false;
		int paramIndex = 0;

		for (String token : tokens) {
			if (token.matches("[A-Za-z]")) { // If it's a command
				currentCommand = token;
				isRelative = currentCommand.equals(currentCommand.toLowerCase());
				paramIndex = 0;
				result.append(currentCommand).append(" ");
			} else {
				if (currentCommand == null) continue;

				double value = Double.parseDouble(token);

				// Determine how to transform the current parameter based on the command
				switch (Character.toLowerCase(currentCommand.charAt(0))) {
					case 'm': case 'l': case 't':
						// x then y
						if (paramIndex % 2 == 0) value = (value + dx) * scaleX;
						else value = (value + dy) * scaleY;
						break;
					case 'h':
						value = (value + dx) * scaleX;
						break;
					case 'v':
						value = (value + dy) * scaleY;
						break;
					case 'c': case 's': case 'q':
						// Cubic and quadratic Bezier curves : (x,y) pairs
						if (paramIndex % 2 == 0) value = (value + dx) * scaleX;
						else value = (value + dy) * scaleY;
						break;
					case 'a':
						// Arc : rx ry x-axis-rotation large-arc-flag sweep-flag x y
						if (paramIndex == 0) value = value * scaleX; // rx
						else if (paramIndex == 1) value = value * scaleY; // ry
						else if (paramIndex == 5) value = (value + dx) * scaleX; // x
						else if (paramIndex == 6) value = (value + dy) * scaleY; // y
						break;
					default:
						// No transformation (ex: Z or unknown)
						break;
				}

				result.append(formatNumber(value)).append(" ");
				paramIndex++;
			}
		}
		return result.toString().trim();
	}*/

	private static List<String> tokenize(String d) {
		List<String> tokens = new ArrayList<>();
		StringBuilder token = new StringBuilder();
		for (char c : d.toCharArray()) {
			if (Character.isLetter(c)) {
				if (token.length() > 0) {
					tokens.add(token.toString());
					token.setLength(0);
				}
				tokens.add(String.valueOf(c));
			} else if (c == '-' || c == '.' || Character.isDigit(c)) {
				token.append(c);
			} else if (Character.isWhitespace(c) || c == ',') {
				if (token.length() > 0) {
					tokens.add(token.toString());
					token.setLength(0);
				}
			}
		}
		if (token.length() > 0) {
			tokens.add(token.toString());
		}
		return tokens;
	}

	static private String formatNumber(double value) {
		if (value == (long) value) {
			return String.format(Locale.US, "%d", (long) value);
		} else {
			return String.format(Locale.US, "%.6f", value)
					.replaceAll("(\\.\\d*?)0+$", "$1")
					.replaceAll("\\.$", "");
		}
	}
}
