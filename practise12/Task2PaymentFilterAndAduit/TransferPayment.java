package semestr1.practise12.Task2PaymentFilterAndAduit;

public class TransferPayment extends Payment{
    public TransferPayment(String id, String shopName, double amount) {
        super(id, shopName, amount);
    }

    @Override
    public double calculateFee() {
        return getAmount() * 0.02 + 20.0;
    }
}
