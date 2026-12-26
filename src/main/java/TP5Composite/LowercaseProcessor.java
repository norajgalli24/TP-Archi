package TP5Composite;

import java.util.Locale;

public class LowercaseProcessor implements Processor {
    @Override
    public String process(String input) {
        return input.toLowerCase(Locale.ROOT);
    }
}
