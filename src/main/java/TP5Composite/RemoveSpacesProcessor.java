package TP5Composite;

public class RemoveSpacesProcessor implements Processor {
    @Override
    public String process(String input) {
        return input.replaceAll("\\s+", "");
    }
}
