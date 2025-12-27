package model;

public class Bus extends Vehicle {
    public Bus(String plate, String subscriptionType) {
        super(plate, subscriptionType);
    }

    @Override
    public double calculateFee(int duration) {
        if (getSubscriptionType().equalsIgnoreCase("Monthly")) return 7000.0;
        if (getSubscriptionType().equalsIgnoreCase("Daily")) return 1000.0;
        return duration * 150.0;
    }
}