package tests;

import Equation.Sqrt;
import Equation.Square;
import Equation.Equation;
import Equation.Box;
import SVG.SVG;
import SVG.SVGElements.SVGLine;

public class TestVictor {
	public static void main(String[] args) {
		TestSize();
	}

	public static void TestSqrt() {
		Equation a = new Square(100, 100);
		Equation b = new Square(200, 100);
		Equation c = new Square(100, 200);

		Sqrt sqrta = new Sqrt(a);
		sqrta.render().write("TestSqrtA.svg");

		Sqrt sqrtb = new Sqrt(b);
		sqrtb.render().write("TestSqrtB.svg");

		Sqrt sqrtc = new Sqrt(c);
		sqrtc.render().write("TestSqrtC.svg");
	}

	public static void TestSize(){
		Equation a = new Square(200, 100);
		Sqrt sqrta = new Sqrt(a);

		Equation boite = new Box(sqrta);
		boite.render().write("TestSize.svg");
	}
}


