package TP1;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public final class Company {

    private final String ceo;
    private final List<Factory> factories;

    private Company(Builder builder) {
        this.ceo = builder.ceo;
        this.factories = List.copyOf(builder.factories);
    }

    public static Builder builder() {
        return new Builder();
    }

    public int currentProductionCapacity() {
        return factories.stream().mapToInt(Factory::totalStock).sum();
    }

    public String report() {
        String content = factories.stream()
                .map(Factory::report)
                .collect(Collectors.joining(", "));
        return ceo.replace(" ", "") + ":|" + content + "|";
    }

    public static final class Builder {
        private String ceo;
        private final List<Factory> factories = new ArrayList<>();

        private Builder() { }

        public Builder ceo(String ceo) {
            this.ceo = ceo;
            return this;
        }

        public Builder factory(String country, String... warehouseValues) {
            factories.add(Factory.of(country, warehouseValues));
            return this;
        }

        public Company build() {
            if (ceo == null || ceo.isBlank()) {
                throw new IllegalStateException("A company needs a CEO");
            }
            return new Company(this);
        }
    }
}