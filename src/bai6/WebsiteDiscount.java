package bai6;

public class WebsiteDiscount implements DiscountStrategy{
    public double applyDiscount(double amount) {
        return amount * 0.9; // giảm 10%
    }
}
