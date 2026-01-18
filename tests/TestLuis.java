package tests;

import Equation.Equation;
import Parseur.Parseur;
import SVG.SVG;

public class TestLuis {
    public static void main(String[] args) {
        Parseur p = new Parseur("\\sum{i=0}{n}{f(x)}");
        Equation eq = p.getEquation();
        System.out.println(eq);
        eq.render().write("test_txt_simple.svg");

        Parseur p2 = new Parseur("\\box{box}");
        Equation eq2 = p2.getEquation();
        System.out.println(eq2);
        eq2.render().write("test_txt_simple2.svg");
    }
}
