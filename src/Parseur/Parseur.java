package Parseur;
import Equation.*;
import Equation.Text;
import Font.Fonts;



public class Parseur {
    Equation equationFinale;

    public Parseur(String equation){
        this.equationFinale = this.parse(equation);
    }

    private int findMatchingBracket(String s, int start) {
        int count = 0;
        System.out.println(s);
        System.out.println("start" + start);

        for (int i = start; i < s.length(); i++) {
            System.out.println(count);
            if (s.charAt(i) == '{') count++;
            if (s.charAt(i) == '}') count--;
            if (count == 0) return i;
            System.out.println(count);
        }
        throw new IllegalArgumentException("Brackets not matched in: " + s);
    }

    private Equation parseFraction(String s) {
        int startNumerateur = s.indexOf('{') + 1;
        int endNumerateur = findMatchingBracket(s, startNumerateur - 1);
        String numStr = s.substring(startNumerateur, endNumerateur);

        int startDenominateur = s.indexOf('{', endNumerateur) + 1;
        int endDenominateur = findMatchingBracket(s, startDenominateur - 1);
        String denomStr = s.substring(startDenominateur, endDenominateur);

        Equation gauche = this.parse(numStr);
        Equation droite = this.parse(denomStr);

        return new Fraction(gauche, droite);
    }

    private Equation parseSqrt(String s) {
        int startContenu = s.indexOf('{') + 1;
        int endContenu = findMatchingBracket(s, startContenu - 1);
        String contenu = s.substring(startContenu, endContenu);

        Equation fils = this.parse(contenu);

        return new Sqrt(fils);
    }

    private Equation parseText(String s) {
        return new Text(s, Fonts.Normal);
    }

    private Equation parseBoundedOperation(String s, String op){
        int startBorneInf = s.indexOf('{');
        int endBorneInf = findMatchingBracket(s, startBorneInf);
        String borneInfStr = s.substring(startBorneInf + 1, endBorneInf);
        Equation borneInf = parse(borneInfStr);
        System.out.println("borneInf :" + borneInfStr);

        int startBorneSup = s.indexOf('{', endBorneInf) + 1;
        int endBorneSup = findMatchingBracket(s, startBorneSup - 1);
        String borneSupStr = s.substring(startBorneSup, endBorneSup);
        System.out.println("borneSup :" + borneSupStr);

        Equation borneSup = parse(borneSupStr);

        int startEq = s.indexOf('{', endBorneSup) + 1;
        int endEq = findMatchingBracket(s, startEq - 1);
        String eqStr = s.substring(startEq, endEq);
        Equation eq = parse(eqStr);

        return new BoundedOperation(op, borneInf, borneSup, eq);
    }

    private Equation parseBox(String s){
        int startTxt = s.indexOf('{');
        int endTxt = findMatchingBracket(s, startTxt);
        String TxtStr = s.substring(startTxt + 1, endTxt);
        Equation Txt = parse(TxtStr);

        return new Box(Txt);
    }

    private Equation parseFactorial(String s){
        int startTxt = s.indexOf('{');
        int endTxt = findMatchingBracket(s, startTxt);
        String TxtStr = s.substring(startTxt + 1, endTxt);
        Equation Txt = parse(TxtStr);

        return new Factorial(Txt);
    }

    private Equation parseExp(String s){
        int startBase = s.indexOf('{') + 1;
        int endBase = findMatchingBracket(s, startBase - 1);
        String baseStr = s.substring(startBase, endBase);

        int startExposant = s.indexOf('{', endBase) + 1;
        int endExposant = findMatchingBracket(s, startExposant - 1);
        String exposantStr = s.substring(startExposant, endExposant);

        Equation base = this.parse(baseStr);
        Equation exposant = this.parse(exposantStr);

        return new Exp(base, exposant);
    }

    private Equation parseSubscript(String s){
        int startBase = s.indexOf('{') + 1;
        int endBase = findMatchingBracket(s, startBase - 1);
        String baseStr = s.substring(startBase, endBase);

        int startExposant = s.indexOf('{', endBase) + 1;
        int endExposant = findMatchingBracket(s, startExposant - 1);
        String exposantStr = s.substring(startExposant, endExposant);

        Equation base = this.parse(baseStr);
        Equation exposant = this.parse(exposantStr);

        return new Subscript(base, exposant);
    }

    private Equation parseBinomial(String s){
        int startBorneInf = s.indexOf('{');
        int endBorneInf = findMatchingBracket(s, startBorneInf);
        String borneInfStr = s.substring(startBorneInf + 1, endBorneInf);
        Equation borneInf = parse(borneInfStr);
        
        int startBorneSup = s.indexOf('{', endBorneInf) + 1;
        int endBorneSup = findMatchingBracket(s, startBorneSup - 1);
        String borneSupStr = s.substring(startBorneSup, endBorneSup);
        Equation borneSup = parse(borneSupStr);

        return new Binomial(borneInf, borneSup);
    }



    private Equation parse(String equation){
        equation = equation.trim();

        if (equation.startsWith("\\frac")) {
            return parseFraction(equation);
        } else if (equation.startsWith("\\sqrt")) {
            return parseSqrt(equation);
        }
        else if (equation.startsWith("\\sum")) {
            return parseBoundedOperation(equation, "Somme");
        }
        else if (equation.startsWith("\\prod")) {
            return parseBoundedOperation(equation, "Produit");
        }
        else if (equation.startsWith("\\int")) {
            return parseBoundedOperation(equation, "Integrale");
        }
        else if (equation.startsWith("\\box")) {
            return parseBox(equation);
        }
        else if (equation.startsWith("\\exp")) {
            return parseExp(equation);
        }
        else if (equation.startsWith("\\fact")) {
            return parseFactorial(equation);
        }
        else if (equation.startsWith("\\bino")) {
            return parseBinomial(equation);
        }
        else if (equation.startsWith("\\sub")) {
            return parseSubscript(equation);
        }
        else {
            return parseText(equation);
        }
    }

    public Equation getEquation() {
        return equationFinale;
    }
}
