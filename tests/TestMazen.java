package tests;

import Equation.Equation;
import Parseur.Parseur;
import SVG.SVG;

public class TestMazen {
    public static void main(String[] args) {
        Parseur p = new Parseur("\\frac{hello}{world}");
        Equation eq = p.getEquation();
        System.out.println(eq);
        eq.render().write("helloworld.svg");
    }
}