package TP4Decorator;

public class ChiffreurCesar implements Chiffreur {
    @Override
    public String chiffrer(String message) {
        StringBuilder resultat = new StringBuilder();
        for (char c : message.toCharArray()) {
            resultat.append((char) (c + 3));
        }
        return resultat.toString();
    }
}
