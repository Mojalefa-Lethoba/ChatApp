package com.globalconnectchats;

public class ValidationUtils {
    public static boolean checkUserName(String username) {
        if (username == null) return false;
        return username.contains("_") && username.length() <= 5;
    }

    public static boolean checkPasswordComplexity(String password) {
        if (password == null || password.length() < 8) return false;
        boolean hasUpper = !password.equals(password.toLowerCase());
        boolean hasDigit = password.matches(".*\\d.*");
        boolean hasSpecial = password.matches(".*[!@#$%^&*()_+\\-=\\[\\]{};':\",./<>?~].*");
        return hasUpper && hasDigit && hasSpecial;
    }

    public static boolean checkCellPhoneNumber(String phoneNumber) {
        if (phoneNumber == null) return false;
        return phoneNumber.matches("^\\+27\\d{1,10}$");
    }

    public static String registerUser(String username, String password) {
        if (!checkUserName(username)) return "The username is incorrectly formatted.";
        if (!checkPasswordComplexity(password)) return "The password does not meet the complexity requirements.";
        return "The two above conditions have been met, and the user has been registered successfully.";
    }
}