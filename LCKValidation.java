package controllers;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import objects.SalaryHistory;
import objects.Worker;

/**
 * Main controller: menu loop + business logic for worker management.
 */
public class LCKValidation {

    private final ArrayList<Worker>        workers  = new ArrayList<>();
    private final ArrayList<SalaryHistory> history  = new ArrayList<>();

    // ── Menu ──────────────────────────────────────────────────────────────────

    public void run() {
        while (true) {
            int choice = displayMenu();
            switch (choice) {
                case 1 -> addWorker();
                case 2 -> changeSalary(true);    // increase
                case 3 -> changeSalary(false);   // decrease
                case 4 -> printSalaryHistory();
                case 5 -> printPayRoll();
                case 6 -> { System.out.println("Goodbye!"); return; }
            }
        }
    }

    private int displayMenu() {
        System.out.println();
        System.out.println("======== Worker Management ========");
        System.out.println("1. Add worker");
        System.out.println("2. Increase salary");
        System.out.println("3. Decrease salary");
        System.out.println("4. Show salary adjustment history");
        System.out.println("5. Show payroll");
        System.out.println("6. Exit");
        System.out.print("Enter your choice: ");
        return Validation.checkNumberLimit(1, 6);
    }

    // ── Feature 1: Add worker ─────────────────────────────────────────────────

    private void addWorker() {
        System.out.print("Enter ID   : ");
        String id = Validation.checkInputID();

        if (Validation.checkIdExists(workers, id)) {
            System.err.println("Error: ID already exists.");
            return;
        }

        System.out.print("Enter name : ");
        String name = Validation.checkInputName();

        System.out.print("Enter age (18-50): ");
        int age = Validation.checkNumberLimit(18, 50);

        System.out.print("Enter work location: ");
        String location = Validation.checkInputString(
                "^[A-Za-z][A-Za-z ]*[A-Za-z]$", "Invalid location. Letters only.");

        System.out.print("Enter salary: ");
        int salary = Validation.checkSalary();

        if (Validation.checkWorkerDuplicate(workers, id, name, age, location, salary)) {
            System.err.println("Error: A worker with identical information already exists.");
            return;
        }

        workers.add(new Worker(id, name, age, location, salary));
        System.out.println("Worker added successfully.");
    }

    // ── Feature 2 & 3: Change salary ─────────────────────────────────────────

    /**
     * @param increase true = increase salary, false = decrease salary
     */
    private void changeSalary(boolean increase) {
        if (workers.isEmpty()) {
            System.err.println("No workers found.");
            return;
        }

        System.out.print("Enter worker ID: ");
        String id = Validation.checkInputID();

        Worker worker = findWorkerById(id);
        if (worker == null) {
            System.err.println("Error: Worker not found.");
            return;
        }

        // ✅ Use dedicated percentage validators with proper bounds
        int percentage = increase
                ? Validation.checkIncreasePercentage()
                : Validation.checkDecreasePercentage();

        int oldSalary    = worker.getSalary();
        int amountChange = (oldSalary * percentage) / 100;
        int newSalary    = increase ? oldSalary + amountChange : oldSalary - amountChange;

        String statusStr = increase ? "UP" : "DOWN";

        // ✅ SalaryHistory now stores both old and new salary
        history.add(new SalaryHistory(statusStr, getCurrentDate(), worker, oldSalary, newSalary));
        worker.setSalary(newSalary);

        System.out.printf("Salary updated: %,d → %,d%n", oldSalary, newSalary);
    }

    // ── Feature 4: Print history ──────────────────────────────────────────────

    private void printSalaryHistory() {
        if (history.isEmpty()) {
            System.out.println("No salary history found.");
            return;
        }
        System.out.println("===== Salary Adjustment History =====");
        Collections.sort(history);   // sorted by date (SalaryHistory.compareTo)
        history.forEach(System.out::println);
    }

    // ── Feature 5: Print payroll ──────────────────────────────────────────────

    private void printPayRoll() {
        System.out.println("===== Worker Payroll =====");
        if (workers.isEmpty()) {
            System.out.println("No workers found.");
            return;
        }
        Collections.sort(workers);   // sorted by ID
        workers.forEach(System.out::println);
    }

    // ── Helpers ───────────────────────────────────────────────────────────────

    private Worker findWorkerById(String id) {
        for (Worker w : workers) {
            if (id.equalsIgnoreCase(w.getId())) {
                return w;
            }
        }
        return null;
    }

    private String getCurrentDate() {
        DateFormat df = new SimpleDateFormat("dd/MM/yyyy");
        return df.format(Calendar.getInstance().getTime());
    }
}
