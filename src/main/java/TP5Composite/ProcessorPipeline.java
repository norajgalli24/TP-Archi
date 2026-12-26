package TP5Composite;

import java.util.ArrayList;
import java.util.List;

public class ProcessorPipeline implements Processor {
    private final List<Processor> processors = new ArrayList<>();

    public void add(Processor processor) {
        processors.add(processor);
    }

    @Override
    public String process(String input) {
        String resultat = input;
        for (Processor processor : processors) {
            resultat = processor.process(resultat);
        }
        return resultat;
    }
}
