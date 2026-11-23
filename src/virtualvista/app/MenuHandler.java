package virtualvista.app;

import java.util.Scanner;

/**
 * Concrete utility class responsible for printing menus and safely reading user inputs.
 * Demonstrates: Scanner input handling, exception recovery, and clean terminal UI formatting.
 */
public class MenuHandler {
    private final Scanner scanner;

    public MenuHandler() {
        this.scanner = new Scanner(System.in);
    }

    public void printWelcomeBanner() {
        System.out.println("================================================================================");
        System.out.println("            VIRTUALVISTA - VIRTUAL TOURISM MANAGEMENT SYSTEM                    ");
        System.out.println("               Explore the World from the Comfort of Your Screen                ");
        System.out.println("================================================================================");
    }

    public void printMainMenu(boolean isAuthenticated, boolean isAdmin, String username) {
        System.out.println("\n--------------------------------------------------");
        if (isAuthenticated) {
            System.out.println(" Logged in as: " + username + (isAdmin ? " [ADMIN]" : " [USER]"));
        } else {
            System.out.println(" Guest Mode (Please Login or Register to Unlock Plans/Favourites)");
        }
        System.out.println("--------------------------------------------------");
        System.out.println(" 1. Explore All Tourist Destinations");
        System.out.println(" 2. Search Destinations (by Name, Country, or Budget)");
        System.out.println(" 3. Filter Destinations by Category");
        System.out.println(" 4. View Destination Details & Reviews");
        System.out.println(" 5. My Favourite Destinations (Bookmarks)");
        System.out.println(" 6. Submit a Review & Rating");
        System.out.println(" 7. Travel Planner (Create / View Itinerary)");
        System.out.println(" 8. Virtual Tourism Trivia Quiz");
        System.out.println(" 9. Travel Tips & Smart Recommendations");
        if (!isAuthenticated) {
            System.out.println(" 10. User Login");
            System.out.println(" 11. Register New Account");
        } else {
            System.out.println(" 10. Logout");
            if (isAdmin) {
                System.out.println(" 11. [Admin] Add New Tourist Destination");
                System.out.println(" 12. [Admin] View All Registered Users");
            }
        }
        System.out.println(" 0. Exit Application");
        System.out.println("--------------------------------------------------");
        System.out.print("Enter your choice: ");
    }

    public int readIntInput() {
        while (true) {
            try {
                String line = scanner.nextLine().trim();
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.print("Invalid number. Please enter a valid integer choice: ");
            }
        }
    }

    public double readDoubleInput() {
        while (true) {
            try {
                String line = scanner.nextLine().trim();
                return Double.parseDouble(line);
            } catch (NumberFormatException e) {
                System.out.print("Invalid amount. Please enter a valid numeric value: ");
            }
        }
    }

    public String readStringInput(String prompt) {
        System.out.print(prompt + ": ");
        return scanner.nextLine().trim();
    }

    public void pauseForUser() {
        System.out.print("\nPress [ENTER] to return to menu...");
        scanner.nextLine();
    }
}
