package TP5Composite;

import java.util.ArrayList;
import java.util.List;

public class EmailPipelineBuilder {
    private final List<Processor> etapes = new ArrayList<>();

    public EmailPipelineBuilder notEmpty() {
        etapes.add(new NotEmptyValidator());
        return this;
    }

    public EmailPipelineBuilder trim() {
        etapes.add(new TrimProcessor());
        return this;
    }

    public EmailPipelineBuilder toLowercase() {
        etapes.add(new LowercaseProcessor());
        return this;
    }

    public EmailPipelineBuilder toUpperCase() {
        etapes.add(new UppercaseProcessor());
        return this;
    }

    public EmailPipelineBuilder removeSpaces() {
        etapes.add(new RemoveSpacesProcessor());
        return this;
    }

    public EmailPipelineBuilder regex(String regex) {
        etapes.add(new RegexValidator(regex));
        return this;
    }

    public Processor build() {
        ProcessorPipeline pipeline = new ProcessorPipeline();
        etapes.forEach(pipeline::add);
        return pipeline;
    }
}
