package semestr1.practise12.Task2PaymentFilterAndAduit;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

public class PaymentProcessor {
    private ArrayList<Payment> payments = new ArrayList<>();
    private HashSet<String> blockedShops;
    private double maxLimit;
    public PaymentProcessor(HashSet<String> blockedShops, double maxLimit){
        this.blockedShops = new HashSet<>(blockedShops);
        this.maxLimit = maxLimit;
    }
    public HashSet<String> getBlockedShopsCopy() {
        return new HashSet<>(blockedShops);
    }

    public ArrayList<Payment> getPaymentsCopy() {
        return new ArrayList<>(payments);
    }

    public double getMaxLimit() {
        return maxLimit;
    }
    public int cleanPayments(){
        int removedCount = 0;
        HashSet<String> seenIds = new HashSet<>();
        Iterator<Payment> it = payments.iterator();
        while (it.hasNext()) {
            Payment p = it.next();
            if (!seenIds.add(p.getId())) {
                System.out.printf("  [ДУБЛІКАТ]      %s | %s (%.2f грн) - видалено!%n",
                        p.getId(), p.getShopName(), p.getAmount());
                it.remove();
                removedCount++;
            } else if (blockedShops.contains(p.getShopName())) {
                System.out.printf("  [ЧОРНИЙ СПИСОК] %s | %s (%.2f грн) - видалено!%n",
                        p.getId(), p.getShopName(), p.getAmount());
                it.remove();
                removedCount++;
            } else if (p.getAmount() > maxLimit) {
                System.out.printf("  [ПОНАД ЛІМІТ]   %s | %s (%.2f грн) - видалено!%n",
                        p.getId(), p.getShopName(), p.getAmount());
                it.remove();
                removedCount++;
            }
        }
        return removedCount;
    }
    public void addPayment(Payment p) {
        payments.add(p);
    }
    public double getTotalGross(){
        double totalGross = 0;
        for (Payment p : payments){
            totalGross = totalGross + p.getAmount();
        }
        return totalGross;
    }
    public double getTotalFees(){
        double totalFees = 0;
        for (Payment p : payments){
            totalFees = totalFees + p.calculateFee();
        }
        return totalFees;
    }
    public HashSet<String> getApprovedShops() {
        HashSet<String> approvedShops = new HashSet<>();
        for (Payment p : payments) {
            approvedShops.add(p.getShopName());
        }
        return approvedShops;
    }
}
