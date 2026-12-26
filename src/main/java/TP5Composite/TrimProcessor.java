package TP5Composite;

public class TrimProcessor implements Processor {
    @Override
    public String process(String input) {
        return input.trim();
    }
}
