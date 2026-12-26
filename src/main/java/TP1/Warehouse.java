package TP1;


public record Warehouse(String name, int stock, int employees) {

    public Warehouse {
        if (stock < 0 || employees < 0) {
            throw new IllegalArgumentException("Stock and employees must be positive");
        }
    }

    public String report() {
        return name + ":" + stock + "-" + employees;
    }
}
