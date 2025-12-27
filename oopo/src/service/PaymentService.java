package service;

import model.Vehicle;
import util.Consts;
import exception.PaymentFailedException;

public class PaymentService {

    public double calculate(Vehicle vehicle, int hours) {
        double fee = vehicle.calculateFee(hours);
        System.out.println("Calculated Fee: " + fee + Consts.CURRENCY);
        return fee;
    }


    public void processPayment(double amount, int method) throws PaymentFailedException {

        if (amount <= 0) {
            throw new PaymentFailedException("Invalid payment amount! Cannot process zero or negative fee.");
        }

        if (method == 1) {
            System.out.println("Payment received via Cash: " + amount);
        } else if (method == 2) {
            System.out.println("Charged to Credit Card: " + amount + " (Using POS device at exit)");
        } else {
            System.out.println("Unknown method. Defaulting to Cash payment.");
        }
    }
}