package Parseur;

import Equation.Equation;

public class ArbreTernaire implements Arbre {
    Equation op;
    Equation b1;
    Equation b2;
    Equation eq;

    ArbreTernaire(Equation op, Equation eq, Equation b1, Equation b2) {
        this.op = op;
        this.eq = eq;
        this.b1 = b1;
        this.b2 = b2;
    }

    @Override
    public String afficherArbre() {
        String g = (b1 instanceof Arbre) ? ((Arbre) b1).afficherArbre() : b1.toString();
        String m = (op instanceof Arbre) ? ((Arbre) op).afficherArbre() : op.toString();
        String d = (b2 instanceof Arbre) ? ((Arbre) b2).afficherArbre() : b2.toString();
        return op.getClass().getSimpleName() + "(" + g + ", " + m + ", " + d + ")";
    }

    Equation getOp() {
        return op;
    }

    Equation getEq() {
        return eq;
    }

    Equation getB1() {
        return b1;
    }

    Equation getB2() {
        return b2;
    }

    void setOp(Equation op) {
        this.op = op;
    }

    void setEq(Equation eq) {
        this.eq = eq;
    }

    void setB1(Equation b1) {
        this.b1 = b1;
    }

    void setB2(Equation b2) {
        this.b2 = b2;
    }
}
