package Parseur;
import Equation.Equation;

public class ArbreBinaire implements Arbre {
    Equation op;
    Equation eq1;
    Equation eq2;

    ArbreBinaire(Equation op, Equation eq1, Equation eq2) {
        this.eq1 = eq1;
        this.eq2 = eq2;
        this.op = op;
    }

    @Override
    public String afficherArbre() {
        String gauche = (eq1 instanceof Arbre) ? ((Arbre) eq1).afficherArbre() : eq1.toString();
        String droite = (eq2 instanceof Arbre) ? ((Arbre) eq2).afficherArbre() : eq2.toString();
        return "(" + gauche + " " + op.getClass().getSimpleName() + " " + droite + ")";
    }

    Equation getEq1(){
        return eq1;
    }

    Equation getEq2(){
        return eq2;
    }

    Equation getOp(){
        return op;
    }

    void setEq1(Equation eq1){
        this.eq1 = eq1;
    }

    void setEq2(Equation eq2){
        this.eq2 = eq2;
    }

    void setOp(Equation op){
        this.op = op;
    }
}
