package PatternPrototype;

import java.util.List;

public class Main {

    public static void main(String[] args) {

        RegistreDossiers registre = new RegistreDossiers();

        // 1. Création et enregistrement des deux modèles
        DossierInscription modeleLicence = new DossierInscription("LICENCE", List.of(
                new Formulaire("Fiche d'inscription"),
                new Reglement("Règlement intérieur", "2026"),
                new PieceJustificative("Copie CIN", "PDF")));

        DossierInscription modeleMaster = new DossierInscription("MASTER", List.of(
                new Formulaire("Fiche d'inscription"),
                new Reglement("Charte de recherche", "1.0"),
                new PieceJustificative("Relevé de notes", "PDF")));

        registre.enregistrerModele("LICENCE", modeleLicence);
        registre.enregistrerModele("MASTER", modeleMaster);

        // 2. Retraits (la clé est insensible à la casse : "licence" fonctionne aussi)
        DossierInscription amina   = registre.retirerDossier("LICENCE", "Amina");
        DossierInscription youssef = registre.retirerDossier("licence", "Youssef");
        DossierInscription karim   = registre.retirerDossier("MASTER", "Karim");

        // 3. Modifications du dossier d'Amina
        ((Formulaire) amina.getDocument(0)).remplirChamp("nom", "Amina");
        ((Reglement) amina.getDocument(1)).approuver();
        ((PieceJustificative) amina.getDocument(2)).marquerFournie();
        amina.ajouterDocument(new Formulaire("Demande de bourse"));

        // 4. Modification du modèle LOCAL après enregistrement
        ((Formulaire) modeleLicence.getDocument(0)).remplirChamp("nom", "INTRUS");
        modeleLicence.ajouterDocument(new PieceJustificative("Photo", "JPG"));

        // 5. Vérification
        System.out.println("===== AMINA (modifié) =====");
        System.out.println(amina);
        System.out.println("===== YOUSSEF (doit être intact) =====");
        System.out.println(youssef);
        System.out.println("===== KARIM (doit être intact) =====");
        System.out.println(karim);
        System.out.println("===== MODELE LOCAL (modifié) =====");
        System.out.println(modeleLicence);

        // Preuve que le REGISTRE est intact : on retire un nouveau dossier
        System.out.println("===== NOUVEAU DOSSIER LICENCE issu du registre =====");
        System.out.println(registre.retirerDossier("Licence", "Test"));

        // Cas d'erreur
        try {
            registre.retirerDossier("DOCTORAT", "Sara");
        } catch (IllegalArgumentException e) {
            System.out.println("Erreur attendue : " + e.getMessage());
        }
    }
}
