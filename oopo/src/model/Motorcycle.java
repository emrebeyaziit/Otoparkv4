package model;

public class Motorcycle extends Vehicle {
    public Motorcycle(String plate, String subscriptionType) {
        super(plate, subscriptionType);
    }

    @Override
    public double calculateFee(int duration) {
        if (getSubscriptionType().equalsIgnoreCase("Monthly")) return 3000.0;
        if (getSubscriptionType().equalsIgnoreCase("Daily")) return 300.0;
        return duration * 30.0;
    }
}