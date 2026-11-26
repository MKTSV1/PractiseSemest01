package semestr1.practise12.Task2PaymentFilterAndAduit;

public class CardPayment extends Payment{
    public CardPayment(String id, String shopName, double amount) {
        super(id, shopName, amount);
    }

    @Override
    public double calculateFee() {
        return getAmount() * 0.015;
    }
}
