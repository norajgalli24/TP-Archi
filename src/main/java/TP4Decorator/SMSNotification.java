package TP4Decorator;

public class SMSNotification implements Notification {
    @Override
    public boolean envoyer(String message, String destinataire) {
        System.out.println("[SMS] A : " + destinataire + " | Message : " + message);
        double valeur = Math.random();
        if (valeur < 0.05) {
            System.out.println("[SMS] Erreur: Opérateur télécom inaccessible");
            return false;
        }
        return true;
    }

    @Override
    public String getCanal() {
        return "SMS";
    }
}
