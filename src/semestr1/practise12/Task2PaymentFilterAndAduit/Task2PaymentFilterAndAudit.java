package semestr1.practise12.Task2PaymentFilterAndAduit;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;

public class Task2PaymentFilterAndAudit {
    public static void main(String[] args) {
        HashSet<String> blockedShops = new HashSet<>(Arrays.asList("ScamShop", "FakeStore"));
        double maxLimit = 20000.0;
        PaymentProcessor processor = new PaymentProcessor(blockedShops, maxLimit);
        processor.addPayment(new CardPayment("P-01", "Rozetka", 4000.0));
        processor.addPayment(new TransferPayment("P-02", "Comfy", 10000.0));
        processor.addPayment(new CardPayment("P-01", "Rozetka", 4000.0));
        processor.addPayment(new CardPayment("P-03", "ScamShop", 5000.0));
        processor.addPayment(new TransferPayment("P-04", "LuxWatch", 25000.0));
        processor.addPayment(new CardPayment("P-05", "Rozetka", 2000.0));
        processor.addPayment(new TransferPayment("P-06", "Allo", 5000.0));
        HashSet<String> blockedCopy = processor.getBlockedShopsCopy();
        int initialCount = processor.getPaymentsCopy().size();
        System.out.println("================ 🛡️ БАНКІВСЬКИЙ ПЛАТІЖНИЙ ФІЛЬТР 🛡️ ================");
        System.out.println("Чорний список магазинів [" + blockedCopy.size() + "]: " + blockedCopy);
        System.out.printf("Ліміт одного платежу: %.2f грн | Вхідних платежів: %d%n",
                processor.getMaxLimit(), initialCount);
        System.out.println("\n--- Очищення черги через Iterator.remove() ---");
        int removedCount = processor.cleanPayments();
        ArrayList<Payment> approvedPayments = processor.getPaymentsCopy();
        System.out.println("\n--- Схвалені платежі (залишилось " + approvedPayments.size() + ") ---");
        for (Payment p : approvedPayments) {
            System.out.printf("  %s | %-8s | Сума: %8.2f | Комісія: %6.2f | Нетто: %8.2f грн%n",
                    p.getId(), p.getShopName(), p.getAmount(), p.calculateFee(), p.getNetAmount());
        }
        double totalGross = processor.getTotalGross();
        double totalFees = processor.getTotalFees();
        double totalNet = totalGross - totalFees;
        HashSet<String> uniqueShops = processor.getApprovedShops();
        System.out.println("\n--- Фінансовий підсумок ---");
        System.out.println("Видалено платежів: " + removedCount + " | Схвалено: " + approvedPayments.size());
        System.out.printf("Загальна сума (брутто): %.2f грн%n", totalGross);
        System.out.printf("Загальна комісія:       %.2f грн%n", totalFees);
        System.out.printf("Чиста сума (нетто):     %.2f грн%n", totalNet);
        System.out.println("Унікальні магазини [" + uniqueShops.size() + "]: " + uniqueShops);
        System.out.println("======================================================================");
    }
}