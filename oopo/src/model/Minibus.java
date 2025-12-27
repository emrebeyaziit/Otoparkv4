package model;

public class Minibus extends Vehicle {
    public Minibus(String plate, String subscriptionType) {
        super(plate, subscriptionType);
    }

    @Override
    public double calculateFee(int duration) {
        if (getSubscriptionType().equalsIgnoreCase("Monthly")) return 5000.0;
        if (getSubscriptionType().equalsIgnoreCase("Daily")) return 600.0;
        return duration * 75.0;
    }
}