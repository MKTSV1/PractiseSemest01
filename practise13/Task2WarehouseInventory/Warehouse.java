package semestr1.practise13.Task2WarehouseInventory;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class Warehouse {
    private HashMap<String, Product> catalog = new HashMap<>();
    private HashMap<String, Integer> stock = new HashMap<>();

    public boolean addProduct(Product p, int initialQty) {
        if (p == null || initialQty < 0 || catalog.containsKey(p.getSku())) {
            return false;
        }
        catalog.put(p.getSku(), p);
        stock.put(p.getSku(), initialQty);
        return true;
    }

    public boolean restock(String sku, int amount) {
        if (!catalog.containsKey(sku) || amount <= 0) {
            return false;
        }
        stock.put(sku, stock.getOrDefault(sku, 0) + amount);
        return true;
    }

    public boolean sell(String sku, int qty) {
        int currentQty = stock.getOrDefault(sku, 0);
        if (qty <= 0 || currentQty < qty) {
            return false;
        }
        stock.put(sku, currentQty - qty);
        return true;
    }

    public int removeOutOfStock() {
        int removedCount = 0;
        Iterator<Map.Entry<String,Integer>> it = stock.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, Integer> entry = it.next();
            if (entry.getValue() == 0) {
                String sku = entry.getKey();
                it.remove();
                catalog.remove(sku);
                removedCount++;
            }
        }
        return removedCount;
    }

    public double getTotalInventoryValue() {
        double total = 0.0;
        for (Map.Entry<String, Integer> entry : stock.entrySet()) {
            String sku = entry.getKey();
            int qty = entry.getValue();
            Product product = catalog.get(sku);
            if (product != null) {
                total += product.getPrice() * qty;
            }
        }
        return total;
    }

    public HashMap<String, Integer> getStockCopy() {
        return new HashMap<>(stock);
    }

    public Product getProduct(String sku) {
        return catalog.get(sku);
    }
}