package model;

public class Bicycle extends Vehicle {
    public Bicycle(String plate, String subscriptionType) {
        super(plate, subscriptionType);
    }

    @Override
    public double calculateFee(int duration) {
        return 0.0; // Bicycles are free.
    }
}