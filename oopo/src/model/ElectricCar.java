package model;

public class ElectricCar extends Vehicle {
    public ElectricCar(String plate, String subscriptionType) {
        super(plate, subscriptionType);
    }

    @Override
    public double calculateFee(int duration) {
        // Çevre dostu indirim
        if (getSubscriptionType().equalsIgnoreCase("Monthly")) return 3500.0;
        if (getSubscriptionType().equalsIgnoreCase("Daily")) return 350.0;
        return duration * 40.0;
    }
}