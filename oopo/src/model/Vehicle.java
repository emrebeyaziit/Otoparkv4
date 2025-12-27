package model;

import java.io.Serializable;

public abstract class Vehicle implements Serializable {
    private String plate;
    private String subscriptionType; // Hourly, Daily, Monthly
    private static final long serialVersionUID = 1L;

    public Vehicle(){}
    public Vehicle(String plate, String subscriptionType) {
        this.plate = plate;
        this.subscriptionType = subscriptionType;
    }

    public abstract double calculateFee(int duration);

    public String getPlate() {
        return plate;
    }

    public String getSubscriptionType() {
        return subscriptionType;
    }
}