package TP4Decorator;

public class ChiffrementDecorator extends NotificationDecorator {
    private final Chiffreur chiffreur;

    public ChiffrementDecorator(Notification notification, Chiffreur chiffreur) {
        super(notification);
        this.chiffreur = chiffreur;
    }

    @Override
    public boolean envoyer(String message, String destinataire) {
        return super.envoyer(chiffreur.chiffrer(message), destinataire);
    }
}
