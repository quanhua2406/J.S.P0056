package controllers;

import java.util.ArrayList;
import java.util.Scanner;
import objects.Worker;

/**
 * Utility class providing validated user-input helpers.
 * All methods are static — this class is never instantiated.
 */
public class Validation {

    private static final Scanner sc = new Scanner(System.in);

    // ── Number helpers ────────────────────────────────────────────────────────

    /**
     * Reads an integer in [min, max] (inclusive). Loops until valid.
     */
    public static int checkNumberLimit(int min, int max) {
        while (true) {
            try {
                int result = Integer.parseInt(sc.nextLine().trim());
                if (result < min || result > max) {
                    System.err.printf("Please enter a number between %d and %d.%n", min, max);
                } else {
                    return result;
                }
            } catch (NumberFormatException e) {
                System.err.println("Invalid input. Please enter a valid number.");
            }
        }
    }

    /**
     * Reads a positive salary (> 0). Loops until valid.
     */
    public static int checkSalary() {
        while (true) {
            try {
                int result = Integer.parseInt(sc.nextLine().trim());
                if (result <= 0) {                          // ✅ Fixed: 0 is no longer accepted
                    System.err.println("Value must be greater than 0. Please try again.");
                } else {
                    return result;
                }
            } catch (NumberFormatException e) {
                System.err.println("Invalid input. Please enter a valid positive number.");
            }
        }
    }

    /**
     * Reads a percentage for salary increase: 1 – 1000 (%).
     */
    public static int checkIncreasePercentage() {
        System.out.print("Enter percentage to increase (1-1000%): ");
        return checkNumberLimit(1, 1000);
    }

    /**
     * Reads a percentage for salary decrease: 1 – 99 (%).
     * Keeps salary always > 0.
     */
    public static int checkDecreasePercentage() {
        System.out.print("Enter percentage to decrease (1-99%): ");
        return checkNumberLimit(1, 99);
    }

    // ── String helpers ────────────────────────────────────────────────────────

    /**
     * Reads a non-empty string matching the given regex. Loops until valid.
     */
    public static String checkInputString(String regex, String errorMessage) {
        while (true) {
            String input = sc.nextLine().trim();
            if (input.isEmpty()) {
                System.err.println("Input must not be empty.");
                continue;
            }
            if (input.matches(regex)) {
                return input;
            }
            System.err.println(errorMessage);
        }
    }

    /**
     * Reads a full name: letters + spaces only, 2–50 chars (normalised).
     */
    public static String checkInputName() {
        final String NAME_REGEX = "^[A-Za-z][A-Za-z ]*[A-Za-z]$";
        while (true) {
            String raw = sc.nextLine();
            String name = raw.trim().replaceAll("\\s+", " ");   // normalise spaces

            if (name.isEmpty()) {
                System.err.println("Name must not be empty.");
                continue;
            }
            if (name.length() < 2) {
                System.err.println("Name must be at least 2 characters. Please try again.");
                continue;
            }
            if (name.length() > 50) {
                System.err.println("Name must not exceed 50 characters. Please try again.");
                continue;
            }
            if (!name.matches(NAME_REGEX)) {
                System.err.println("Name may only contain letters and spaces. Please try again.");
                continue;
            }
            return name;
        }
    }

    /**
     * Reads a worker ID: alphanumeric only, 3–20 chars, no spaces.
     */
    public static String checkInputID() {
        final String ID_REGEX = "^[A-Za-z0-9]{3,20}$";
        while (true) {
            String input = sc.nextLine().trim();
            if (input.isEmpty()) {
                System.err.println("ID must not be empty.");
                continue;
            }
            if (!input.matches(ID_REGEX)) {
                System.err.println("ID must be 3-20 alphanumeric characters (no spaces). Please try again.");
                continue;
            }
            return input;
        }
    }

    // ── Business-rule helpers ─────────────────────────────────────────────────

    /**
     * Returns true if a worker with the given id already exists (case-insensitive).
     */
    public static boolean checkIdExists(ArrayList<Worker> workers, String id) {
        for (Worker w : workers) {
            if (id.equalsIgnoreCase(w.getId())) {
                return true;
            }
        }
        return false;
    }

    /**
     * Returns true if an identical worker (all fields match) already exists.
     */
    public static boolean checkWorkerDuplicate(ArrayList<Worker> workers,
                                               String id, String name, int age,
                                               String workLocation, int salary) {
        for (Worker w : workers) {
            if (id.equalsIgnoreCase(w.getId())
                    && name.equalsIgnoreCase(w.getName())
                    && age == w.getAge()
                    && workLocation.equalsIgnoreCase(w.getWorkLocation())
                    && salary == w.getSalary()) {
                return true;
            }
        }
        return false;
    }
}
