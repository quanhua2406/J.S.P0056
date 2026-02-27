/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controllers;

import java.util.ArrayList;
import java.util.Scanner;
import objects.Worker;

/**
 *
 * @author Admin
 */
public class Validation {

    private final static Scanner sc = new Scanner(System.in);
    private static final String REGE_CODE = "[A-Za-z]+";
    private static final String REGE_NAME = "[A-Za-z]+";

    //check user input number limit
    public static int checkNumberLimit(int min, int max) {
        while (true) {
            try {
                int result = Integer.parseInt(sc.nextLine().trim());
                if (result < min || result > max) {
                    throw new NumberFormatException();
                }
                return result;
            } catch (NumberFormatException e) {
                System.err.println("Invalid input.Please input again!");
            }
        }
    }

    public static String checkInputString(String regex, String errolMessage) {
        while (true) {
            String input = sc.nextLine().trim();
            if (input.isEmpty()) {
                System.out.println("input is not empty");
                continue;
            }
            if (input.matches(regex)) {
                return input;
            } else {
                System.out.println(errolMessage);
            }
        }
    }

    public static String checkInputName() {
        while (true) {
            String name = sc.nextLine();

            String inputTrim = name.trim();
            if (inputTrim.isEmpty()) {
                System.err.println("Name is not empty");
                continue;
            }
            // 2. Chuẩn hóa: thay thế nhiều khoảng trắng liên tiếp bằng 1 khoảng trắng
            String normallizedInput = inputTrim.replaceAll("\\s+", " ");
            // 3. Check length trên input đã chuẩn hóa: 2-50 ký tự
            if (normallizedInput.length() < 2) {
                System.out.println("Name must be at least 2 letter . Please input again!");
                continue;
            } else if (normallizedInput.length() > 50) {
                System.out.println("Name must be less than 50 letter . Please input again!");
                continue;
            }
            // 4. Check chỉ chứa chữ cái và khoảng trắng
            // Regex: chỉ chữ cái (A-Za-z) và khoảng trắng
            String nameRegex = "^[A-Za-z][A-Za-z ]*[A-Za-z]$";
            if (!normallizedInput.matches(nameRegex)) {
                System.err.println("Name can only contain letters and spaces. Please enter again:");
                continue;
            }
            return normallizedInput;
        }
    }

    public static String checkInputID() {
        while (true) {
            String input = sc.nextLine().trim();
            if (input.isEmpty()) {
                System.err.println("ID is not empty");
                continue;
            }
            if (input.contains(" ")) {
                System.err.println("ID is not space!");
                continue;
            }
            String idRegex = "^[A-Za-z0-9]+$";
            if (!input.matches(idRegex)) {
                System.err.println("Id just have letter and number!");
                continue;
            }
            if (input.length() < 3) {
                System.err.println("Id too short!");
                continue;
            } else if (input.length() > 20) {
                System.err.println("Id too long!");
                continue;
            }
            return input;
        }
    }

    // check id must be existed in DB.
    public static boolean checkIdExists(ArrayList<Worker> lw, String id) {
        //check from first to last list id worker exist or not
        for (Worker worker : lw) {
            if (id.equalsIgnoreCase(worker.getId())) {
                return true;
            }
        }
        return false;
    }

    //check salary must be greater than 0
    public static int checkSalary() {
        while (true) {
            try {
                int result = Integer.parseInt(sc.nextLine().trim());
                if (result < 0) {
                    throw new NumberFormatException();
                }
                return result;
            } catch (NumberFormatException e) {
                System.err.println("Salary must be greater than 0");
                System.out.print("Enter again: ");
            }
        }
    }

    //check worker duplicate
    public static boolean checkWorkerDuplicate(ArrayList<Worker> lw, String id,
            String name, int age, String workLocation, int salary) {
        for (Worker worker : lw) {
            if (id.equalsIgnoreCase(worker.getId())
                    && name.equalsIgnoreCase(worker.getName())
                    && age == worker.getAge()
                    && workLocation.equalsIgnoreCase(worker.getWorkLocation())
                    && salary == worker.getSalary()) {
                return true;
            }
        }
        return false;
    }
}
