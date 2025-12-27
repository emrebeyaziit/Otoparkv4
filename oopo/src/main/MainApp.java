package main;

import model.Customer;
// Imported services individually for cleaner code
import service.AuthService;
import service.EntryManager;
import service.ExitManager;
import service.ReportService;
import util.FileManager;
import util.InputReader;
import util.Repository;
import exception.AuthenticationException;
import exception.SystemErrorException;

public class MainApp {
    public static void main(String[] args) {
        // Our Database (In-memory list)
        Repository<Customer> database = new Repository<>();

        // Initializing managers
        EntryManager entryManager = new EntryManager();
        ExitManager exitManager = new ExitManager();
        ReportService reportService = new ReportService();
        AuthService authService = new AuthService();

        FileManager.loadFromFile(database);

        System.out.println("PARKING LOT AUTOMATION V4.0");

        // --- LOGIN SYSTEM ---
        boolean authenticated = false;
        while (!authenticated) {
            try {
                System.out.println("\n--- SYSTEM LOGIN ---");
                String user = InputReader.readString("Username (admin): ");
                String pass = InputReader.readString("Password (12345): ");
                authService.login(user, pass);
                authenticated = true;
            } catch (AuthenticationException e) {
                System.out.println("ERROR: " + e.getMessage());
            }
        }

        // --- MAIN MENU ---
        boolean running = true;
        while (running) {
            try {
                System.out.println("\n--- MAIN MENU ---");
                System.out.println("1 - Vehicle Entry");
                System.out.println("2 - Vehicle Exit");
                System.out.println("3 - Report / List");
                System.out.println("0 - Shutdown System");

                int choice = InputReader.readInt("Your Choice: ");

                switch (choice) {
                    case 1:
                        entryManager.handleEntry(database);
                        break;
                    case 2:
                        exitManager.handleExit(database);
                        break;
                    case 3:
                        reportService.listAllVehicles(database);
                        break;
                    case 0:
                        running = false;
                        FileManager.saveToFile(database);
                        System.out.println("System shutting down safely...");
                        break;
                    default:
                        throw new SystemErrorException("Invalid Menu Selection! Please enter 0-3.");
                }
            } catch (SystemErrorException e) {
                System.out.println("CRITICAL WARNING: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Unknown Error: " + e.getMessage());
            }
        }
    }
}