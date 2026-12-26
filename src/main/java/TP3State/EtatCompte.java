package TP3State;


/** Un etat recoit le solde et retourne le nouveau solde : il ne connait pas Compte. */
public interface EtatCompte {
    default double deposer(double solde, double montant) {
        return solde + montant;
    }

    default double retirer(double solde, double montant) {
        return solde - montant;
    }
}
