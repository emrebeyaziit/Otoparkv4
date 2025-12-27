package util;

import java.util.Scanner;

public class InputReader {
    private static Scanner scanner = new Scanner(System.in);

    // Read String input
    public static String readString(String message) {
        System.out.print(message);
        // trim() removes leading and trailing whitespace to prevent errors
        return scanner.nextLine().trim();
    }

    // Read Integer input (Error safe)
    public static int readInt(String message) {
        int value = 0;
        boolean valid = false;
        while (!valid) {
            try {
                System.out.print(message);
                String input = scanner.nextLine();
                value = Integer.parseInt(input.trim()); // trim is important here too
                valid = true;
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a number.");
            }
        }
        return value;
    }
}