package bai6;

public class FirstTimeDiscount implements DiscountStrategy{
    public double applyDiscount(double amount) {
        return amount * 0.85;
    }
}
