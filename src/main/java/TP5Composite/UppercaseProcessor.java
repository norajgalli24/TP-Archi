package TP5Composite;

import java.util.Locale;

public class UppercaseProcessor implements Processor {
    @Override
    public String process(String input) {
        return input.toUpperCase(Locale.ROOT);
    }
}
