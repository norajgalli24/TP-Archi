package TP1;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public final class Factory {

    private final String countryInitial;
    private final List<Warehouse> warehouses;

    private Factory(String countryInitial, List<Warehouse> warehouses) {
        this.countryInitial = countryInitial;
        this.warehouses = List.copyOf(warehouses);
    }

    /** values = stock1, employees1, stock2, employees2, ... */
    public static Factory of(String country, String... values) {
        if (country == null || country.isBlank()) {
            throw new IllegalArgumentException("Country is required");
        }
        if (values.length == 0 || values.length % 2 != 0) {
            throw new IllegalArgumentException(
                    "Each warehouse needs a stock and an employee count");
        }

        String initial = country.substring(0, 1).toUpperCase();
        List<Warehouse> warehouses = new ArrayList<>();
        for (int i = 0; i < values.length; i += 2) {
            String name = initial + "e" + (i / 2 + 1);
            warehouses.add(new Warehouse(
                    name, Integer.parseInt(values[i]), Integer.parseInt(values[i + 1])));
        }
        return new Factory(initial, warehouses);
    }

    public int totalStock() {
        return warehouses.stream().mapToInt(Warehouse::stock).sum();
    }

    public String report() {
        String content = warehouses.stream()
                .map(Warehouse::report)
                .collect(Collectors.joining(","));
        return countryInitial + ":<" + content + ">";
    }
}
