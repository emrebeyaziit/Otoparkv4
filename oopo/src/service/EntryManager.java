package service;

import model.*;
import util.InputReader;
import util.Repository;
import exception.CapacityExceededException;
import exception.InvalidInputException;
import exception.InvalidPlateException;
import exception.ParkingFullException;

public class EntryManager {
    // Defining services here
    private ValidationService validationService = new ValidationService();
    private CapacityManager capacityManager = new CapacityManager();
    private LogService logService = new LogService();

    public void handleEntry(Repository<Customer> repo) {
        try {
            // 1. Capacity Check
            capacityManager.checkCapacity(repo.size());

            // 2. Physical limit check (Extra security)
            if (repo.size() >= 50) {
                throw new ParkingFullException("No physical spots available.");
            }

            System.out.println("--- NEW VEHICLE ENTRY ---");
            System.out.println("(Type '0' to cancel at any time)");

            // Getting Name and Surname
            String name = InputReader.readString("Customer Name: ");
            if (name.equals("0")) return;
            String surname = InputReader.readString("Customer Surname: ");

            // Phone Loop (Ask again on error)
            String phone = "";
            while (true) {
                try {
                    phone = InputReader.readString("Phone Number: ");
                    if (phone.equals("0")) return;
                    validationService.validatePhone(phone); // Validate
                    break; // Break loop if no issue
                } catch (InvalidInputException e) {
                    System.out.println("Error: " + e.getMessage());
                }
            }

            // Plate Loop
            String plate = "";
            while (true) {
                try {
                    plate = InputReader.readString("License Plate: ").toUpperCase().trim();
                    if (plate.equals("0")) return;
                    validationService.validatePlate(plate); // Format check

                    // Check if vehicle is already inside
                    if (isVehicleInside(repo, plate)) {
                        System.out.println("Error: Vehicle already inside!");
                        continue;
                    }
                    break;
                } catch (InvalidPlateException e) {
                    System.out.println("Error: " + e.getMessage());
                }
            }

            // Vehicle Type Selection
            System.out.println("Vehicle Types: 1-Car, 2-Motorcycle, 3-Minibus, 4-Truck, 5-SUV, 6-Electric, 7-Bicycle, 8-Bus");
            int type = InputReader.readInt("Select Type (1-8): ");

            // Tariff Selection
            int subChoice = InputReader.readInt("Tariff (1-Hourly, 2-Daily, 3-Monthly): ");
            String subType = (subChoice == 2) ? "Daily" : (subChoice == 3 ? "Monthly" : "Hourly");

            // Create Vehicle
            Vehicle v = createVehicle(type, plate, subType);

            // Removed the unnecessary "new ParkingSlot()" that was here.
            String slotId = "P-" + (repo.size() + 1);

            // Create and Save Customer
            Customer c = new Customer(name, surname, phone, v);
            repo.add(c);

            logService.logInfo("Entry Success: " + plate);
            System.out.println("Entry Complete! Assigned Spot: " + slotId);

        } catch (CapacityExceededException | ParkingFullException e) {
            logService.logError("Capacity Error: " + e.getMessage());
            System.out.println("ERROR: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Unexpected System Error: " + e.getMessage());
        }
    }

    private boolean isVehicleInside(Repository<Customer> repo, String plate) {
        for (Customer c : repo.getAll()) {
            if (c.getVehicle().getPlate().equals(plate)) return true;
        }
        return false;
    }

    private Vehicle createVehicle(int type, String plate, String subType) {
        switch (type) {
            case 1: return new Car(plate, subType);
            case 2: return new Motorcycle(plate, subType);
            case 3: return new Minibus(plate, subType);
            case 4: return new Truck(plate, subType);
            case 5: return new SUV(plate, subType);
            case 6: return new ElectricCar(plate, subType);
            case 7: return new Bicycle(plate, subType);
            case 8: return new Bus(plate, subType);
            default: return new Car(plate, subType);
        }
    }
}