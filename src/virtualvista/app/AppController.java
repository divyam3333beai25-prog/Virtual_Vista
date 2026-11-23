package virtualvista.app;

import virtualvista.model.*;
import virtualvista.service.*;

import java.util.ArrayList;
import java.util.List;

/**
 * Controller class orchestrating business flows and routing menu commands.
 * Demonstrates: Controller pattern, state handling, authorization checks, and friendly UI output.
 */
public class AppController {
    private final MenuHandler menuHandler;
    private final AuthenticationService authService;
    private final UserService userService;
    private final DestinationService destinationService;
    private final SearchService searchService;
    private final FavouriteService favouriteService;
    private final ReviewService reviewService;
    private final TravelPlanService travelPlanService;
    private final QuizService quizService;
    private final RecommendationService recommendationService;

    public AppController(MenuHandler menuHandler,
                         AuthenticationService authService,
                         UserService userService,
                         DestinationService destinationService,
                         SearchService searchService,
                         FavouriteService favouriteService,
                         ReviewService reviewService,
                         TravelPlanService travelPlanService,
                         QuizService quizService,
                         RecommendationService recommendationService) {
        this.menuHandler = menuHandler;
        this.authService = authService;
        this.userService = userService;
        this.destinationService = destinationService;
        this.searchService = searchService;
        this.favouriteService = favouriteService;
        this.reviewService = reviewService;
        this.travelPlanService = travelPlanService;
        this.quizService = quizService;
        this.recommendationService = recommendationService;
    }

    public void start() {
        menuHandler.printWelcomeBanner();
        boolean running = true;

        while (running) {
            boolean isAuth = authService.isAuthenticated();
            boolean isAdmin = authService.isAdmin();
            String username = isAuth ? authService.getCurrentUser().getUsername() : "Guest";

            menuHandler.printMainMenu(isAuth, isAdmin, username);
            int choice = menuHandler.readIntInput();

            switch (choice) {
                case 1:
                    handleViewAllDestinations();
                    break;
                case 2:
                    handleSearchDestinations();
                    break;
                case 3:
                    handleFilterByCategory();
                    break;
                case 4:
                    handleDestinationDetails();
                    break;
                case 5:
                    handleFavourites();
                    break;
                case 6:
                    handleSubmitReview();
                    break;
                case 7:
                    handleTravelPlanner();
                    break;
                case 8:
                    handleQuiz();
                    break;
                case 9:
                    handleTipsAndRecommendations();
                    break;
                case 10:
                    if (!isAuth) {
                        handleLogin();
                    } else {
                        handleLogout();
                    }
                    break;
                case 11:
                    if (!isAuth) {
                        handleRegistration();
                    } else if (isAdmin) {
                        handleAddDestinationAdmin();
                    } else {
                        System.out.println("Invalid option.");
                    }
                    break;
                case 12:
                    if (isAuth && isAdmin) {
                        handleViewUsersAdmin();
                    } else {
                        System.out.println("Invalid option.");
                    }
                    break;
                case 0:
                    System.out.println("\nThank you for using VirtualVista. Safe travels and goodbye!");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice. Please select from the menu options.");
            }
        }
    }

    private void handleViewAllDestinations() {
        System.out.println("\n================================ ALL DESTINATIONS ================================");
        List<Destination> list = destinationService.getAllDestinations();
        if (list.isEmpty()) {
            System.out.println("No destinations currently registered.");
        } else {
            System.out.printf("%-6s | %-15s | %-15s | %-12s | %-12s | %-7s\n", "ID", "Name", "City", "Country", "Category", "Rating");
            System.out.println("----------------------------------------------------------------------------------");
            for (Destination d : list) {
                double avgRating = destinationService.getAverageRating(d.getDestinationId());
                String ratingStr = avgRating > 0 ? String.format("%.1f ★", avgRating) : "No rating";
                System.out.printf("%-6s | %-15s | %-15s | %-12s | %-12s | %-7s\n",
                        d.getDestinationId(), d.getName(), d.getCity(), d.getCountry(), d.getCategory(), ratingStr);
            }
        }
        menuHandler.pauseForUser();
    }

    private void handleSearchDestinations() {
        System.out.println("\n--- SEARCH DESTINATIONS ---");
        System.out.println("1. Search by Name/City");
        System.out.println("2. Search by Country");
        System.out.println("3. Search by Maximum Budget");
        System.out.print("Select search type: ");
        int type = menuHandler.readIntInput();

        List<Destination> results = new ArrayList<>();
        if (type == 1) {
            String kw = menuHandler.readStringInput("Enter destination name or city keyword");
            results = searchService.searchByName(kw);
        } else if (type == 2) {
            String country = menuHandler.readStringInput("Enter country name");
            results = searchService.searchByCountry(country);
        } else if (type == 3) {
            System.out.print("Enter your maximum budget (₹): ");
            double budget = menuHandler.readDoubleInput();
            results = searchService.filterByMaxBudget(budget);
        } else {
            System.out.println("Invalid search type.");
            return;
        }

        displayDestinationList(results, "SEARCH RESULTS");
        menuHandler.pauseForUser();
    }

    private void handleFilterByCategory() {
        System.out.println("\n--- FILTER BY CATEGORY ---");
        System.out.println("Categories: 1. Heritage | 2. Beach | 3. Mountain | 4. Urban");
        System.out.print("Enter category name: ");
        String cat = menuHandler.readStringInput("Category");
        List<Destination> results = searchService.filterByCategory(cat);
        displayDestinationList(results, "CATEGORY: " + cat.toUpperCase());
        menuHandler.pauseForUser();
    }

    private void handleDestinationDetails() {
        String id = menuHandler.readStringInput("\nEnter Destination ID to inspect (e.g., D101)");
        Destination d = destinationService.getDestinationById(id);
        if (d == null) {
            System.out.println("[Notice] No destination found with ID: " + id);
            menuHandler.pauseForUser();
            return;
        }

        double avgRating = destinationService.getAverageRating(id);
        int revCount = destinationService.getReviewCount(id);

        System.out.println("\n================================================================================");
        System.out.println("DESTINATION PROFILE: " + d.getName().toUpperCase() + " (" + d.getCountry() + ")");
        System.out.println("================================================================================");
        System.out.println("Destination ID     : " + d.getDestinationId());
        System.out.println("City & Country     : " + d.getCity() + ", " + d.getCountry());
        System.out.println("Category           : " + d.getCategory());
        System.out.println("Estimated Budget   : ₹" + String.format("%.0f", d.getEstimatedBudget()));
        System.out.println("Best Season to Visit: " + d.getBestTimeToVisit());
        System.out.println("Average Rating     : " + (avgRating > 0 ? String.format("%.1f / 5.0 ★ (%d reviews)", avgRating, revCount) : "Not yet rated"));
        System.out.println("Description        : " + d.getDescription());

        System.out.println("\nKey Tourist Attractions:");
        if (d.getAttractions().isEmpty()) {
            System.out.println("  (No specific attractions recorded)");
        } else {
            for (Attraction a : d.getAttractions()) {
                System.out.println("  • " + a.getName() + " [" + a.getType() + "] - Entry fee: ₹" + String.format("%.0f", a.getEntryFee()));
            }
        }

        System.out.println("\nUser Reviews:");
        List<Review> reviews = reviewService.getReviewsForDestination(id);
        if (reviews.isEmpty()) {
            System.out.println("  No reviews submitted yet. Be the first to review!");
        } else {
            for (Review r : reviews) {
                System.out.println("  ★ " + r.getRating() + "/5 by " + r.getUsername() + ": \"" + r.getComment() + "\" (" + r.getReviewDate() + ")");
            }
        }
        System.out.println("================================================================================");

        if (authService.isAuthenticated()) {
            String favPrompt = favouriteService.isFavourite(authService.getCurrentUser().getUserId(), d.getDestinationId()) ?
                    " [Already in Favourites]" : " 1. Bookmark / Add to Favourites | ";
            System.out.println("Quick actions:" + favPrompt + "2. Plan Trip Here | 0. Back");
            int act = menuHandler.readIntInput();
            if (act == 1) {
                boolean added = favouriteService.addFavourite(authService.getCurrentUser().getUserId(), d.getDestinationId(), d.getName());
                if (added) {
                    System.out.println("[Success] Saved " + d.getName() + " to your favourites!");
                } else {
                    System.out.println("[Notice] Already in your favourites.");
                }
            } else if (act == 2) {
                createPlanPrompt(d);
            }
        }
        menuHandler.pauseForUser();
    }

    private void handleFavourites() {
        if (!authService.isAuthenticated()) {
            System.out.println("\n[Notice] Please log in to manage your favourite destinations.");
            menuHandler.pauseForUser();
            return;
        }

        String userId = authService.getCurrentUser().getUserId();
        List<Favourite> favourites = favouriteService.getUserFavourites(userId);

        System.out.println("\n=========================== MY FAVOURITE DESTINATIONS ===========================");
        if (favourites.isEmpty()) {
            System.out.println("You have not bookmarked any favourite destinations yet.");
        } else {
            for (int i = 0; i < favourites.size(); i++) {
                Favourite f = favourites.get(i);
                System.out.println((i + 1) + ". " + f.getDestinationName() + " (ID: " + f.getDestinationId() + ") - Saved on " + f.getSavedDate());
            }

            System.out.println("\nOptions: 1. Remove a favourite | 0. Back");
            int opt = menuHandler.readIntInput();
            if (opt == 1) {
                String destId = menuHandler.readStringInput("Enter Destination ID to remove");
                boolean removed = favouriteService.removeFavourite(userId, destId);
                if (removed) {
                    System.out.println("[Success] Removed destination from your favourites.");
                } else {
                    System.out.println("[Error] Destination ID not found in your favourites.");
                }
            }
        }
        menuHandler.pauseForUser();
    }

    private void handleSubmitReview() {
        if (!authService.isAuthenticated()) {
            System.out.println("\n[Notice] Please log in to submit reviews and ratings.");
            menuHandler.pauseForUser();
            return;
        }

        System.out.println("\n--- SUBMIT A TRAVEL REVIEW ---");
        String destId = menuHandler.readStringInput("Enter Destination ID (e.g. D101)");
        Destination d = destinationService.getDestinationById(destId);
        if (d == null) {
            System.out.println("[Error] Destination with ID " + destId + " does not exist.");
            menuHandler.pauseForUser();
            return;
        }

        System.out.print("Enter your rating (1 to 5 stars): ");
        int rating = menuHandler.readIntInput();
        String comment = menuHandler.readStringInput("Enter your feedback/experience review");

        boolean ok = reviewService.submitReview(
                authService.getCurrentUser().getUserId(),
                authService.getCurrentUser().getUsername(),
                destId,
                rating,
                comment
        );

        if (ok) {
            System.out.println("[Success] Thank you! Your review for " + d.getName() + " has been recorded.");
        }
        menuHandler.pauseForUser();
    }

    private void handleTravelPlanner() {
        if (!authService.isAuthenticated()) {
            System.out.println("\n[Notice] Please log in to access the Travel Planner.");
            menuHandler.pauseForUser();
            return;
        }

        String userId = authService.getCurrentUser().getUserId();
        System.out.println("\n================================ TRAVEL PLANNER ================================");
        List<TravelPlan> plans = travelPlanService.getUserPlans(userId);

        if (plans.isEmpty()) {
            System.out.println("You have no active travel itineraries.");
        } else {
            for (TravelPlan p : plans) {
                System.out.println("• [Plan ID: " + p.getPlanId() + "] Trip to " + p.getDestinationName());
                System.out.println("   Dates: " + p.getStartDate() + " to " + p.getEndDate() + " | Travelers: " + p.getNumberOfTravelers() + " | Budget: ₹" + p.getEstimatedBudget());
                System.out.println("   Notes: " + p.getNotes());
                System.out.println("--------------------------------------------------------------------------------");
            }
        }

        System.out.println("\nOptions: 1. Create New Travel Plan | 2. Delete a Plan | 0. Back");
        int opt = menuHandler.readIntInput();
        if (opt == 1) {
            String dId = menuHandler.readStringInput("Enter Destination ID");
            Destination dest = destinationService.getDestinationById(dId);
            if (dest == null) {
                System.out.println("[Error] Destination not found.");
            } else {
                createPlanPrompt(dest);
            }
        } else if (opt == 2) {
            String pId = menuHandler.readStringInput("Enter Plan ID to delete (e.g. PLAN-XXXXX)");
            boolean deleted = travelPlanService.deleteTravelPlan(pId, userId);
            if (deleted) {
                System.out.println("[Success] Plan deleted successfully.");
            } else {
                System.out.println("[Error] Plan ID not found or unauthorized.");
            }
        }
        menuHandler.pauseForUser();
    }

    private void createPlanPrompt(Destination d) {
        System.out.println("\n--- Creating Itinerary for " + d.getName() + " ---");
        String startDate = menuHandler.readStringInput("Start Date (YYYY-MM-DD)");
        String endDate = menuHandler.readStringInput("End Date (YYYY-MM-DD)");
        System.out.print("Number of Travelers: ");
        int travelers = menuHandler.readIntInput();
        System.out.print("Estimated Total Budget in ₹ (Suggested ~ ₹" + String.format("%.0f", d.getEstimatedBudget()) + "): ");
        double budget = menuHandler.readDoubleInput();
        String notes = menuHandler.readStringInput("Personal notes / packing reminders");

        boolean created = travelPlanService.createTravelPlan(
                authService.getCurrentUser().getUserId(),
                d.getDestinationId(),
                d.getName(),
                startDate,
                endDate,
                travelers,
                budget,
                notes
        );
        if (created) {
            System.out.println("[Success] Travel plan created and saved permanently!");
        }
    }

    private void handleQuiz() {
        System.out.println("\n========================= VIRTUAL TOURISM TRIVIA QUIZ =========================");
        System.out.println("Test your world tourism and cultural knowledge! Answer all 5 questions.");
        List<QuizQuestion> questions = quizService.getQuestions();
        List<Integer> answers = new ArrayList<>();

        for (int i = 0; i < questions.size(); i++) {
            QuizQuestion q = questions.get(i);
            System.out.println("\nQuestion " + (i + 1) + ": " + q.getQuestionText());
            for (int j = 0; j < q.getOptions().size(); j++) {
                System.out.println("  " + (j + 1) + ". " + q.getOptions().get(j));
            }
            System.out.print("Your answer (1-" + q.getOptions().size() + "): ");
            int ans = menuHandler.readIntInput() - 1; // 0-indexed
            answers.add(ans);
        }

        String uid = authService.isAuthenticated() ? authService.getCurrentUser().getUserId() : "GUEST";
        String uname = authService.isAuthenticated() ? authService.getCurrentUser().getUsername() : "Guest Adventurer";

        QuizResult res = quizService.evaluateQuiz(uid, uname, answers);

        System.out.println("\n============================= QUIZ SCORECARD =============================");
        System.out.println("Score      : " + res.getScore() + " / " + res.getTotalQuestions());
        System.out.printf("Percentage : %.1f%%\n", res.getPercentage());
        System.out.println("Title/Badge: " + res.getGrade());
        System.out.println("Completed  : " + res.getCompletionDate());
        System.out.println("==========================================================================");

        System.out.println("\nReview of Answers:");
        for (int i = 0; i < questions.size(); i++) {
            QuizQuestion q = questions.get(i);
            int userAns = answers.get(i);
            boolean isCorrect = q.isCorrect(userAns);
            System.out.println("Q" + (i + 1) + ": " + (isCorrect ? "✔ CORRECT" : "✘ INCORRECT"));
            System.out.println("   Correct Answer: " + q.getOptions().get(q.getCorrectOptionIndex()));
            System.out.println("   Explanation   : " + q.getExplanation());
        }

        menuHandler.pauseForUser();
    }

    private void handleTipsAndRecommendations() {
        System.out.println("\n==================== SMART RECOMMENDATIONS & TRAVEL TIPS ====================");
        System.out.println("1. Get Destination Recommendations by Category & Budget");
        System.out.println("2. Read Practical Travel Tips");
        System.out.print("Select choice: ");
        int ch = menuHandler.readIntInput();

        if (ch == 1) {
            String cat = menuHandler.readStringInput("Preferred Category (Heritage/Beach/Mountain/Urban or ALL)");
            System.out.print("Maximum budget limit in ₹ (or 0 for no limit): ");
            double maxBudget = menuHandler.readDoubleInput();

            List<Destination> list = recommendationService.getRecommendations(cat, maxBudget);
            displayDestinationList(list, "RECOMMENDED DESTINATIONS");
        } else if (ch == 2) {
            List<TravelTip> tips = recommendationService.getAllTips();
            System.out.println("\nEssential Tips for Travelers:");
            for (TravelTip t : tips) {
                System.out.println("• [" + t.getCategory() + "] " + t.getTitle() + ": " + t.getContent());
            }
        }
        menuHandler.pauseForUser();
    }

    private void handleLogin() {
        System.out.println("\n--- USER LOGIN ---");
        String username = menuHandler.readStringInput("Username");
        String password = menuHandler.readStringInput("Password");

        if (authService.login(username, password)) {
            System.out.println("\n[Success] Welcome back, " + authService.getCurrentUser().getUsername() + "!");
        } else {
            System.out.println("\n[Error] Invalid username or password. Please try again.");
        }
        menuHandler.pauseForUser();
    }

    private void handleLogout() {
        authService.logout();
        System.out.println("\n[Success] Logged out successfully.");
        menuHandler.pauseForUser();
    }

    private void handleRegistration() {
        System.out.println("\n--- NEW ACCOUNT REGISTRATION ---");
        String username = menuHandler.readStringInput("Choose Username");
        String password = menuHandler.readStringInput("Choose Password (min 4 chars)");
        String email = menuHandler.readStringInput("Email Address");

        if (userService.registerUser(username, password, email)) {
            System.out.println("\n[Success] Account registered successfully! You can now log in.");
        }
        menuHandler.pauseForUser();
    }

    private void handleAddDestinationAdmin() {
        System.out.println("\n--- [ADMIN] ADD NEW DESTINATION ---");
        String id = menuHandler.readStringInput("Destination ID (e.g. D111)");
        if (destinationService.getDestinationById(id) != null) {
            System.out.println("[Error] Destination ID already exists!");
            menuHandler.pauseForUser();
            return;
        }

        String name = menuHandler.readStringInput("Destination Name");
        String country = menuHandler.readStringInput("Country");
        String city = menuHandler.readStringInput("City");
        String desc = menuHandler.readStringInput("Description");
        String cat = menuHandler.readStringInput("Category (Heritage/Beach/Mountain/Urban)");
        System.out.print("Estimated Budget (₹): ");
        double budget = menuHandler.readDoubleInput();
        String bestTime = menuHandler.readStringInput("Best Time to Visit");

        Destination dest = new Destination(id, name, country, city, desc, cat, budget, bestTime);

        System.out.print("Number of key attractions to add: ");
        int attrCount = menuHandler.readIntInput();
        for (int i = 0; i < attrCount; i++) {
            String aName = menuHandler.readStringInput("Attraction " + (i + 1) + " Name");
            String aType = menuHandler.readStringInput("Attraction Type (Monument/Museum/Park)");
            System.out.print("Attraction Entry Fee (₹): ");
            double aFee = menuHandler.readDoubleInput();
            dest.addAttraction(new Attraction("A-" + id + "-" + (i + 1), aName, aType, aFee));
        }

        destinationService.addDestination(dest);
        System.out.println("\n[Success] New destination added and permanently saved!");
        menuHandler.pauseForUser();
    }

    private void handleViewUsersAdmin() {
        System.out.println("\n--- [ADMIN] REGISTERED USERS LIST ---");
        List<User> users = userService.getAllUsers();
        System.out.printf("%-8s | %-15s | %-25s | %-8s\n", "User ID", "Username", "Email", "Role");
        System.out.println("----------------------------------------------------------------------");
        for (User u : users) {
            System.out.printf("%-8s | %-15s | %-25s | %-8s\n", u.getUserId(), u.getUsername(), u.getEmail(), u.getRole());
        }
        menuHandler.pauseForUser();
    }

    private void displayDestinationList(List<Destination> list, String header) {
        System.out.println("\n==================== " + header + " ====================");
        if (list.isEmpty()) {
            System.out.println("No matching destinations found.");
            return;
        }
        System.out.printf("%-6s | %-15s | %-15s | %-12s | %-10s | %-10s\n", "ID", "Name", "City", "Country", "Category", "Budget");
        System.out.println("--------------------------------------------------------------------------------");
        for (Destination d : list) {
            System.out.printf("%-6s | %-15s | %-15s | %-12s | %-10s | ₹%-9.0f\n",
                    d.getDestinationId(), d.getName(), d.getCity(), d.getCountry(), d.getCategory(), d.getEstimatedBudget());
        }
    }
}
