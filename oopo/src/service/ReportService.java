package service;

import model.Customer;
import util.Repository; // New Import

public class ReportService {

    // Accepts Generic Repository
    public void listAllVehicles(Repository<Customer> repo) {
        System.out.println("--- PARKING LOT LIST ---");
        if (repo.isEmpty()) {
            System.out.println("Parking lot seems empty.");
            return;
        }

        for (Customer c : repo.getAll()) {
            System.out.println("Plate: " + c.getVehicle().getPlate() +
                    " | Owner: " + c.getName() + " " + c.getSurname() +
                    " | Type: " + c.getVehicle().getClass().getSimpleName());
        }
    }
}