package TP4Decorator;


public class EmailNotification implements Notification {

    @Override
    public boolean envoyer(String message, String destinataire) {
        System.out.println("[EMAIL] Envoi à " + destinataire + " : " + message);

        double valeur = Math.random();
        if (valeur < 0.05) {            // échec dans 5% des cas
            System.out.println("[EMAIL] Erreur: Serveur SMTP indisponible");
            return false;
        }
        return true;
    }

    @Override
    public String getCanal() {
        return "EMAIL";
    }
}

