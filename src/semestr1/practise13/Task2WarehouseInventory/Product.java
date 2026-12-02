package semestr1.practise13.Task2WarehouseInventory;

public class Product {
    private String sku;
    private String name;
    private double price;

    public Product(String sku, String name, double price) {
        if (sku == null || sku.isBlank()) {
            throw new IllegalArgumentException("SKU не може бути порожнім");
        }
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Назва товару не може бути порожньою");
        }
        if (price <= 0) {
            throw new IllegalArgumentException("Ціна має бути більшою за 0");
        }
        this.sku = sku;
        this.name = name;
        this.price = price;
    }

    public String getSku() {
        return sku;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return sku + " (" + name + ", " + String.format("%.2f", price) + " грн)";
    }
}