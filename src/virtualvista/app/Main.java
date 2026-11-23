package virtualvista.app;

import virtualvista.repository.*;
import virtualvista.service.*;
import virtualvista.util.DataInitializer;

import java.io.File;

/**
 * Main application bootstrap class.
 * Demonstrates: Dependency injection in pure Java, file paths setup, startup data initialization.
 */
public class Main {
    public static void main(String[] args) {
        // Resolve data storage directory
        String dataDir = "data";
        File dir = new File(dataDir);
        if (!dir.exists()) {
            // Also check relative to project root
            dataDir = "c:" + File.separator + "Virtual_Vista" + File.separator + "data";
        }

        String userFile = dataDir + File.separator + "users.txt";
        String destFile = dataDir + File.separator + "destinations.txt";
        String revFile = dataDir + File.separator + "reviews.txt";
        String favFile = dataDir + File.separator + "favourites.txt";
        String planFile = dataDir + File.separator + "travelplans.txt";

        // 1. Initialize Repositories
        UserRepository userRepository = new UserRepository(userFile);
        DestinationRepository destinationRepository = new DestinationRepository(destFile);
        ReviewRepository reviewRepository = new ReviewRepository(revFile);
        FavouriteRepository favouriteRepository = new FavouriteRepository(favFile);

        // 2. Seed realistic sample data if files are empty
        DataInitializer.initializeDataIfEmpty(destinationRepository, userRepository, reviewRepository);

        // 3. Initialize Services
        UserService userService = new UserService(userRepository);
        AuthenticationService authService = new AuthenticationService(userRepository);
        DestinationService destinationService = new DestinationService(destinationRepository, reviewRepository);
        SearchService searchService = new SearchService(destinationRepository);
        FavouriteService favouriteService = new FavouriteService(favouriteRepository);
        ReviewService reviewService = new ReviewService(reviewRepository);
        TravelPlanService travelPlanService = new TravelPlanService(planFile);
        QuizService quizService = new QuizService();
        RecommendationService recommendationService = new RecommendationService(destinationRepository);

        // 4. Initialize Menu and Controller
        MenuHandler menuHandler = new MenuHandler();
        AppController appController = new AppController(
                menuHandler,
                authService,
                userService,
                destinationService,
                searchService,
                favouriteService,
                reviewService,
                travelPlanService,
                quizService,
                recommendationService
        );

        // 5. Start Application
        appController.start();
    }
}
