package semestr1.practise12.Task2PaymentFilterAndAduit;

import java.util.Objects;

public abstract class Payment {
private final String id;
private final String shopName;
private final double amount;
public Payment(String id,String shopName,double amount) {
    this.id = id;
    this.shopName = shopName;
    if (amount <= 0) {
        throw new IllegalArgumentException("Сума має бути більша за 0!");
    }
    this.amount = amount;
}

    public double getAmount() {
        return amount;
    }

    public String getId() {
        return id;
    }

    public String getShopName() {
        return shopName;
    }
    public abstract double calculateFee();
    public double getNetAmount(){
        return amount - calculateFee();
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Payment payment = (Payment) o;
        return Objects.equals(id, payment.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}
