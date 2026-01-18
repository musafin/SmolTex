package Parseur;
import Equation.Equation;

public class ArbreUnaire implements Arbre {
    Equation eq;

    ArbreUnaire(Equation eq) {
        this.eq = eq;
    }

    @Override
    public String afficherArbre() {
        String enfant = (eq instanceof Arbre) ? ((Arbre) eq).afficherArbre() : eq.toString();
        return eq.getClass().getSimpleName() + "(" + enfant + ")";
    }

    Equation getEquation() {
        return eq;
    }

    void setEquation(Equation eq) {
        this.eq = eq;
    }
}
