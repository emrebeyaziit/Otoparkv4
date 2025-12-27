package model;

public class SUV extends Vehicle {
    public SUV(String plate, String subscriptionType) {
        super(plate, subscriptionType);
    }

    @Override
    public double calculateFee(int duration) {
        // SUV tarifesi biraz daha pahalı olsun
        if (getSubscriptionType().equalsIgnoreCase("Monthly")) return 4500.0;
        if (getSubscriptionType().equalsIgnoreCase("Daily")) return 500.0;
        return duration * 60.0;
    }
}