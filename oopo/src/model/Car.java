package model;

import java.io.Serializable;

public class Car extends Vehicle implements Serializable {
    private static final long serialVersionUID = 1L;
    public Car(){
        super();
    }
    public Car(String plate, String subscriptionType) {
        super(plate, subscriptionType);
    }

    @Override
    public double calculateFee(int duration) {
        if (getSubscriptionType().equalsIgnoreCase("Monthly")) return 4000.0;
        if (getSubscriptionType().equalsIgnoreCase("Daily")) return 400.0;
        return duration * 50.0;
    }
}