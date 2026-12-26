package TP4Decorator;

public class Main {
    public static void main(String[] args) {
        Notification notification = new ChiffrementDecorator(
                new RetryDecorator(new EmailNotification(), 3),
                new ChiffreurCesar());

        notification.envoyer("Bonjour, votre commande est prête", "client@example.com");
    }
}
