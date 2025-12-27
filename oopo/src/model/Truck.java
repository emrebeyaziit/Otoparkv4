package model;

public class Truck extends Vehicle {
    public Truck(String plate, String subscriptionType) {
        super(plate, subscriptionType);
    }

    @Override
    public double calculateFee(int duration) {
        if (getSubscriptionType().equalsIgnoreCase("Monthly")) return 6500.0;
        if (getSubscriptionType().equalsIgnoreCase("Daily")) return 800.0;
        return duration * 100.0;
    }
}