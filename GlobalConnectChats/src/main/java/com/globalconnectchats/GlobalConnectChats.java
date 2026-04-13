
package com.globalconnectchats;

import java.util.Scanner;

public class GlobalConnectChats {
    private static final Scanner sc = new Scanner(System.in);
    private static final UserDatabase userDb = UserDatabase.getInstance();
    private static User currentUser = null;

    public static void main(String[] args) {
        displayRules();
        while (true) {
            if (currentUser == null) {
                showMainMenu();
            } else {
                // After successful login, display welcome and exit
                System.out.println("\n" + LoginService.getWelcomeMessage(currentUser));
                System.out.println("\nExiting Global Connect Chats. Goodbye!");
                System.exit(0);
            }
        }
    }

    private static void displayRules() {
        System.out.println("\n=== GLOBAL CONNECT CHATS - REGISTRATION RULES ===\n");
        System.out.println("1. Username: contains '_' and length ≤ 5");
        System.out.println("2. Password: ≥8 chars, 1 capital, 1 digit, 1 special");
        System.out.println("3. Cell Phone: South Africa (+27) – auto-added if missing");
        System.out.println("   Example: '0712345678' becomes '+27712345678'\n");
        System.out.print("Press Enter to continue...");
        sc.nextLine();
    }

    private static void showMainMenu() {
        System.out.println("\n--- GLOBAL CONNECT CHATS ---");
        System.out.println("1. Register");
        System.out.println("2. Login");
        System.out.println("3. Exit");
        System.out.print("Choice: ");
        String opt = sc.nextLine().trim();
        switch (opt) {
            case "1": register(); break;
            case "2": login(); break;
            case "3": System.out.println("Goodbye!"); System.exit(0);
            default: System.out.println("Invalid option.");
        }
    }

    private static void register() {
        System.out.println("\n--- REGISTRATION ---");
        System.out.print("First Name: "); String first = sc.nextLine().trim();
        System.out.print("Last Name: ");  String last  = sc.nextLine().trim();
        if (first.isEmpty() || last.isEmpty()) {
            System.out.println("First and last name required.");
            return;
        }
        System.out.print("Username (max 5 chars, must contain '_'): ");
        String username = sc.nextLine().trim();
        System.out.print("Password (complex): ");
        String password = sc.nextLine();
        System.out.print("Cell Phone (e.g., 0712345678 or +27712345678): ");
        String rawPhone = sc.nextLine().trim();

        // Auto-add +27
        String phone = rawPhone;
        if (!phone.startsWith("+27")) {
            phone = phone.replaceAll("^0+", "");
            phone = "+27" + phone;
        }

        // Validation
        if (!ValidationUtils.checkUserName(username)) {
            System.out.println("USERNAME IS NOT CORRECTLY FORMATTED; Please ensure that your username contains an underscore and is no more than five characters in length.");
            return;
        } else System.out.println("USERNAME SUCCESSFULLY CAPTURED.");

        if (!ValidationUtils.checkPasswordComplexity(password)) {
            System.out.println("PASSWORD IS NOT CORRECTLY FORMATTED; Please ensure the password contains at least eight characters, a capital letter, a number and a special character.");
            return;
        } else System.out.println("PASSWORD SUCCESSFULLY CAPTURED.");

        if (!ValidationUtils.checkCellPhoneNumber(phone)) {
            System.out.println("CELL PHONE NUMBER INCORRECTLY FORMATTED OR DOES NOT CONTAIN INTERNATIONAL CODE (+27).");
            return;
        } else System.out.println("CELL PHONE NUMBERS SUCCESSFULLY ADDED.");

        User newUser = new User(first, last, username, password, phone);
        if (userDb.addUser(newUser)) {
            System.out.println(ValidationUtils.registerUser(username, password) + " (Account created!)");
        } else {
            System.out.println("Username already exists.");
        }
    }

    private static void login() {
        System.out.println("\n--- LOGIN ---");
        System.out.print("Username: "); String username = sc.nextLine().trim();
        System.out.print("Password: "); String password = sc.nextLine();
        User user = userDb.findUserByUsername(username);
        if (user != null && user.getPassword().equals(password)) {
            currentUser = user;
            // The welcome message will be shown in main() then exit
        } else {
            System.out.println("USERNAME OR PASSWORD INCORRECT, PLEASE TRY AGAIN.");
        }
    }
}