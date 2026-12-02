package semestr1.practise13.Task2WarehouseInventory;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

public class Task2WarehouseInventory {
    public static void main(String[] args) {
        Warehouse warehouse = new Warehouse();
        warehouse.addProduct(new Product("SKU-1", "Ноутбук Lenovo", 28000.0), 3);
        warehouse.addProduct(new Product("SKU-2", "Мишка Logitech", 1200.0), 5);
        warehouse.addProduct(new Product("SKU-3", "Клавіатура Keychron", 3500.0), 2);
        warehouse.addProduct(new Product("SKU-4", "Кабель USB-C", 250.0), 4);
        System.out.println("============== СКЛАД ТОВАРІВ (WAREHOUSE) ==============");
        System.out.printf("Початкова вартість складу (%d позиції): %.2f грн%n",
                warehouse.getStockCopy().size(), warehouse.getTotalInventoryValue());
        System.out.println("\n--- Операції руху товарів ---");
        if (warehouse.restock("SKU-2", 3)) {
            System.out.println("Поповнення SKU-2 (+3 шт.)  → залишок: " + warehouse.getStockCopy().get("SKU-2"));
        }
        if (warehouse.sell("SKU-1", 1)) {
            System.out.println("Продаж SKU-1 (-1 шт.)     → залишок: " + warehouse.getStockCopy().get("SKU-1"));
        }
        if (warehouse.sell("SKU-3", 2)) {
            System.out.println("Продаж SKU-3 (-2 шт.)     → залишок: " + warehouse.getStockCopy().get("SKU-3"));
        }
        if (!warehouse.sell("SKU-4", 10)) {
            int available = warehouse.getStockCopy().getOrDefault("SKU-4", 0);
            System.out.println("Відхилено продаж SKU-4 (10 шт.) — на складі лише " + available + " шт.!");
        }
        if (warehouse.sell("SKU-4", 4)) {
            System.out.println("Продаж SKU-4 (-4 шт.)     → залишок: " + warehouse.getStockCopy().get("SKU-4"));
        }
        HashMap<String, Integer> beforeCleanup = warehouse.getStockCopy();
        int removedCount = warehouse.removeOutOfStock();
        HashMap<String, Integer> afterCleanup = warehouse.getStockCopy();
        List<String> removedSkus = new ArrayList<>();
        for (String sku : beforeCleanup.keySet()) {
            if (!afterCleanup.containsKey(sku)) {
                removedSkus.add(sku);
            }
        }
        Collections.sort(removedSkus);
        System.out.println("\n--- Очищення нульових залишків через Iterator ---");
        System.out.println("🗑️Видалено позицій із залишком 0: " + removedCount + " (" + String.join(", ", removedSkus) + ")");
        System.out.println("• Активних позицій залишилось: " + afterCleanup.size());
        List<String> activeSkus = new ArrayList<>(afterCleanup.keySet());
        Collections.sort(activeSkus);
        for (String sku : activeSkus) {
            Product p = warehouse.getProduct(sku);
            int qty = afterCleanup.get(sku);
            double sum = p.getPrice() * qty;
            System.out.printf("• %s (%s): %d шт. x %-8.2f = %.2f грн%n",
                    sku, p.getName(), qty, p.getPrice(), sum);
        }
        System.out.printf("  Підсумкова вартість складу: %.2f грн%n", warehouse.getTotalInventoryValue());
        System.out.println("============================================================");
    }
}