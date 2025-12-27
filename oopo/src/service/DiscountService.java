package service;

public class DiscountService {

    public double applyDiscount(double originalFee, String customerType) {
        if (customerType.equalsIgnoreCase("Student")) {
            System.out.println(">> Student discount applied (20%)");
            return originalFee * 0.80;
        } else if (customerType.equalsIgnoreCase("Staff")) {
            System.out.println(">> Staff discount applied (50%)");
            return originalFee * 0.50;
        }
        return originalFee;
    }
}