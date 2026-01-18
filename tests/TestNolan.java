package tests;

import Equation.Equation;
import Equation.Square;
import Equation.Fraction;
import Equation.Symboles;
import Equation.Text;
import Equation.Box;
import Equation.Character;
import Equation.BoundedOperation;
import Font.FontData;
import Font.Fonts;
import SVG.SVG;
import SVG.SVGElements.SVGLine;
import SVG.SVGElements.SVGPath;


public class TestNolan {
	public static void main(String[] args) {
		TestRenderChars();
		TestFraction();
		TestString();
		TestStringOnString();
		TestRenderChar();
		TestSVGPath();
		TestNewFont();
		TestSymboles();
		TestScaleOf();
		TestBoundedOperation();
	}

	public static void TestFraction() {
		Equation a = new Square(100, 100);
		Equation b = new Square(200, 100);

		a.render().write("TestFractionA.svg");
		b.render().write("TestFractionB.svg");

		Equation frac = new Fraction(a, b);
		frac.render().write("TestFractionAsurB.svg");
	}

	public static void TestString() {
		Equation a = new Text("Hello World", Fonts.Normal);
		a.render().write("TestStringHelloWorld.svg");

		Equation b = new Square(200, 100);
		Equation frac = new Fraction(a, b);
		frac.render().write("TestStringHelloWorldSurB.svg");
	}

	public static void TestStringOnString() {
		Equation a = new Text("a+b", Fonts.Normal);
		Equation b = new Text("sinus", Fonts.Normal);
		Equation frac = new Fraction(a, b);
		frac.render().write("TestStringOnStringCosSurSinus.svg");

	}

	/*public static void TestPath() {
		SVGPath svgPath = new SVGPath("M129 29q0 31 37 34t88 5t72 26q14 18 28 74l267 1067q12 53 12 59q0 25 -23.5 32t-93.5 9h-12q-41 0 -41 29q0 35 47 35h600q205 0 294 -93.5t89 -207.5q0 -170 -162 -311.5t-399 -141.5h-291l-127 -506q-6 -20 -6 -37q0 -36 76 -36h4h22q68 0 68 -31q0 -35 -41 -35 q-6 0 -38 2t-86 3t-118 1q-59 0 -109 -1t-81 -2t-39 -1q-37 0 -37 27zM649 700h240q246 0 342 160q33 55 56.5 144.5t23.5 148.5q0 88 -64 135q-61 47 -207 47h-139q-63 0 -80.5 -12t-32.5 -68z");
		svgPath.resize(0.2,0.2);
		SVG svg = new SVG(1000, 1000);
		svg.addElement(svgPath);
		svg.write("TestPath.svg");
	}*/

	public static void TestRenderChar(){
		Equation a = new Character("D", Fonts.Normal);
		SVG svg = a.render();
		svg.addElement(new SVGLine(0, 200, 200, 200));
		svg.addElement(new SVGLine(200, 0, 200, 200));
		svg.write("TestRenderChar.svg");
	}

	public static void TestRenderChars(){
		String HelloWorld = "HellWrlHelloWorld!";
		SVG svg = new SVG(0, 200);
		for (int i = 0; i < HelloWorld.length(); i++) {
			char c = HelloWorld.charAt(i);
			Equation a = new Character(String.valueOf(c), Fonts.Normal);
			SVG svg_a = a.render();
			System.out.println(svg.getWidth());
			svg_a.moveTo(svg.getWidth(), 0);
			svg.addElements(svg_a.getCopyElements());
			svg.setWidth(svg.getWidth() + svg_a.getWidth());
		}
		svg.write("TestRenderChars.svg");
	}


	public static void TestSVGPath(){
		FontData fontData = Fonts.Normal.getFontData();
		SVGPath svgPath = new SVGPath(fontData.getFontPath("D"));
		svgPath.scaleOf(0.3, 0.3);
		svgPath.scaleOf(1, -1);
		svgPath.moveTo(500, 500);
		System.out.println(svgPath.getSVGPath());

		SVG svg = new SVG(2000, 2000);
		svg.addElement(svgPath);

		svg.write("TESTSVGPath.svg");
	}


	public static void TestNewFont(){
		String HelloWorld = "HellWrlHelloWorld";
		Equation text = new Text(HelloWorld, Fonts.Normal);
		Equation box = new Box(text);
		box.render().write("TestNewFont.svg");
	}


	public static void TestSymboles(){
		Equation text = new Symboles("Pi");
		Equation box = new Box(text);
		box.render().write("TestSymbolesPi.svg");

		Equation text1 = new Symboles("Somme");
		Equation box1 = new Box(text1);
		box1.render().write("TestSymbolesSomme.svg");

		Equation text2 = new Symboles("Produit");
		Equation box2 = new Box(text2);
		box2.render().write("TestSymbolesProduit.svg");
	}

	public static void TestScaleOf(){

		Equation text = new Symboles("Pi");
		Equation text2 = new Symboles("Somme");
		Equation frac = new Fraction(text, text2);
		Equation box = new Box(frac);
		SVG svg = box.render();
		svg.scaleOf(0.3, 0.3);
		svg.write("TestScaleOfPi.svg");
	}

	public static void TestBoundedOperation(){
		Equation equation = new Text("TestBoundedOperation", Fonts.Normal);
		Equation box = new Box(equation);
		Equation text = new BoundedOperation("Produit", new Text("keqze"), new Text("n"), box);
		Equation box2 = new Box(text);

		Equation text2 = new BoundedOperation("Integrale", new Text("c"), new Text("ll"), box2);
		text2.render().write("TestBoundedOperation.svg");

	}



}


