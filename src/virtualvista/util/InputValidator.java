package virtualvista.util;

import java.util.regex.Pattern;

/**
 * Concrete utility class for validating user input across the application.
 * Demonstrates: Regular expressions (Pattern matching), static methods, and input sanitation.
 */
public class InputValidator {

    private static final Pattern EMAIL_PATTERN = 
        Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");

    /**
     * Checks if a string is non-null and not empty after trimming.
     */
    public static boolean isNotEmpty(String input) {
        return input != null && !input.trim().isEmpty();
    }

    /**
     * Validates that username is at least 3 characters and contains only letters/numbers/underscores.
     */
    public static boolean isValidUsername(String username) {
        if (!isNotEmpty(username)) return false;
        String trimmed = username.trim();
        return trimmed.length() >= 3 && trimmed.matches("^[a-zA-Z0-9_]+$");
    }

    /**
     * Validates password strength (minimum 4 characters for student-level project ease).
     */
    public static boolean isValidPassword(String password) {
        return isNotEmpty(password) && password.trim().length() >= 4;
    }

    /**
     * Validates standard email address format using regex.
     */
    public static boolean isValidEmail(String email) {
        if (!isNotEmpty(email)) return false;
        return EMAIL_PATTERN.matcher(email.trim()).matches();
    }

    /**
     * Validates that rating is an integer between 1 and 5 inclusive.
     */
    public static boolean isValidRating(int rating) {
        return rating >= 1 && rating <= 5;
    }

    /**
     * Validates that a budget value is positive.
     */
    public static boolean isValidBudget(double budget) {
        return budget > 0.0;
    }

    /**
     * Validates simple YYYY-MM-DD date format.
     */
    public static boolean isValidDateFormat(String dateStr) {
        if (!isNotEmpty(dateStr)) return false;
        return dateStr.trim().matches("^\\d{4}-\\d{2}-\\d{2}$");
    }
}
