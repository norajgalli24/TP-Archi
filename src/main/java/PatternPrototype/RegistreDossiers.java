package PatternPrototype;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

public class RegistreDossiers {

    private final Map<String, DossierInscription> modeles = new HashMap<>();

    // Clé insensible à la casse : on normalise toujours en majuscules
    private String normaliser(String cle) {
        return cle.toUpperCase(Locale.ROOT);
    }

    public void enregistrerModele(String cle, DossierInscription modele) {
        // On stocke un CLONE : le registre est protégé des modifications externes
        modeles.put(normaliser(cle), modele.cloner());
    }

    public DossierInscription retirerDossier(String cle, String nomEtudiant) {
        DossierInscription modele = modeles.get(normaliser(cle));
        if (modele == null) {
            throw new IllegalArgumentException("Aucun modèle enregistré pour la clé : " + cle);
        }
        DossierInscription dossier = modele.cloner();   // clone du modèle
        dossier.setNomEtudiant(nomEtudiant);
        return dossier;
    }
}
