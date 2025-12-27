package service;

import model.Customer;
import util.InputReader;
import util.Repository; // New Import
import exception.VehicleNotFoundException;

public class ExitManager {
    private PaymentService paymentService = new PaymentService();
    private DiscountService discountService = new DiscountService();
    private LogService logService = new LogService();

    // Changed List<Customer> to Repository<Customer>
    public void handleExit(Repository<Customer> repo) {
        try {
            String plate = InputReader.readString("Plate to exit: ");
            if (plate.equals("0")) return;

            Customer found = findCustomer(repo, plate);
            if (found == null) {
                throw new VehicleNotFoundException("Vehicle with this plate not found inside!");
            }

            int hours = 1;
            if (found.getVehicle().getSubscriptionType().equalsIgnoreCase("Hourly")) {
                hours = InputReader.readInt("Hours parked: ");
            }

            double rawAmount = paymentService.calculate(found.getVehicle(), hours);

            String discountType = "None";
            System.out.println("Discount Group? (1-None, 2-Student, 3-Staff)");
            int discChoice = InputReader.readInt("Selection: ");
            if (discChoice == 2) discountType = "Student";
            if (discChoice == 3) discountType = "Staff";

            double finalAmount = discountService.applyDiscount(rawAmount, discountType);
            System.out.println("FINAL AMOUNT TO PAY: " + finalAmount + " TL");

            int method = InputReader.readInt("Payment Method (1-Cash, 2-Card): ");
            paymentService.processPayment(finalAmount, method);

            // Removing from Generic Repository
            repo.remove(found);

            logService.logInfo("Vehicle Exited: " + plate + " | Paid: " + finalAmount);
            System.out.println("Exit Complete. Have a nice day!");

        } catch (VehicleNotFoundException e) {
            logService.logError("Exit Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Error during process: " + e.getMessage());
        }
    }

    private Customer findCustomer(Repository<Customer> repo, String plate) {
        // Using Generic method getAll()
        for (Customer c : repo.getAll()) {
            if (c.getVehicle().getPlate().equalsIgnoreCase(plate)) {
                return c;
            }
        }
        return null;
    }
}