package TP3State;

public class Compte {
    private double solde;
    private EtatCompte etat = new CompteNormal();
    private final EtatTransitionManager manager;

    public Compte(EtatTransitionManager manager) {
        this.manager = manager;
    }

    public void deposer(double montant) {
        solde = etat.deposer(solde, montant);
        etat = manager.prochainEtat(this, etat);
    }

    public void retirer(double montant) {
        solde = etat.retirer(solde, montant);
        etat = manager.prochainEtat(this, etat);
    }

    public double getSolde() {
        return solde;
    }

    public String getEtatName() {
        return etat.getClass().getSimpleName();
    }
}
