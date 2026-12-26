package TP3State;

public class CompteBloque implements EtatCompte {
    @Override
    public double retirer(double solde, double montant) {
        System.out.println("Retrait refuse : compte bloque.");
        return solde;
    }
}
