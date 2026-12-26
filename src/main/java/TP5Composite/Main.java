package TP5Composite;

public class Main {
    public static void main(String[] args) {
        Processor pipeline = new EmailPipelineBuilder()
                .notEmpty()
                .trim()
                .toLowercase()
                .removeSpaces()
                .regex("^[A-Z0-9._%+-]+@[A-Z0-9.-]+\\.[A-Z]{2,}$")
                .build();

        String result = pipeline.process(" TEST .email@ example.com ");
        System.out.println(result); // test.email@example.com
    }
}

