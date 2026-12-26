package TP5Composite;

public class NotEmptyValidator implements Processor {
    @Override
    public String process(String input) {
        if (input == null || input.trim().isEmpty()) {
            throw new IllegalArgumentException("La chaîne est vide ou null");
        }
        return input;
    }
}
