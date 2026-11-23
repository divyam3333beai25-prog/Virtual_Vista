# VIRTUALVISTA - EVALUATION 1 VIVA & DEFENSE GUIDE
## Subject: Programming in Java | B.Tech CSE (2nd Year)

---

### 1. General Project Questions (Any Member)

**Q1: What is VirtualVista?**
> **Answer:** VirtualVista is an object-oriented Java desktop tourism management system. It enables users to browse world tourist destinations, filter by budget and category, bookmark favourites, write reviews, create custom travel itineraries, and take educational quizzes. All data persists permanently using clean local file handling.

**Q2: How many classes are in this project, and how are they organized?**
> **Answer:** The project contains exactly 30 concrete Java classes organized into 5 packages following separation of concerns:
> 1. `app` (3 classes): Main entry point, controller, and menu handler.
> 2. `model` (11 classes): Core domain entities (User, Admin, Destination, Attraction, etc.).
> 3. `service` (9 classes): Business logic, calculations, and search algorithms.
> 4. `repository` (4 classes): File I/O persistence and in-memory caches.
> 5. `util` (3 classes): File manager, regex input validation, and initial data seeding.

**Q3: How does the application store data? Did you use a database?**
> **Answer:** To make the application self-contained, lightweight, and completely free of database configuration hurdles during college evaluation, we implemented file persistence using `FileManager.java`. Data is stored in pipe-delimited (`|`) text files inside the `data/` directory (`destinations.txt`, `users.txt`, `reviews.txt`, `favourites.txt`, `travelplans.txt`). When the application starts, repositories load these files into Collections.

---

### 2. Member 1 Defense Questions (Application & Destination Module)
*Assigned Classes: `Main`, `AppController`, `MenuHandler`, `Destination`, `Attraction`, `DestinationCategory`, `DestinationRepository`, `DestinationService`, `SearchService`*

**Q4: How does the application start and navigate?**
> **Answer:** `Main.java` instantiates the repositories, calls `DataInitializer.initializeDataIfEmpty()` to populate initial sample data if files are blank, connects the services, and passes them to `AppController`. The controller runs a `while(running)` loop with a `switch-case` driving actions through `MenuHandler`.

**Q5: How does your Destination model demonstrate Object-Oriented Composition?**
> **Answer:** In `Destination.java`, each destination contains a `List<Attraction>` attribute. Instead of flattening attraction details into primitive fields, each key landmark is its own object (`Attraction.java`), illustrating the *"has-a"* composition relationship.

**Q6: How does the search and filtering mechanism work?**
> **Answer:** `SearchService.java` provides multiple search routines (`searchByName`, `searchByCountry`, `filterByCategory`, `filterByMaxBudget`). It iterates over the collection of destinations from `DestinationRepository`, applies `.toLowerCase().contains()` for case-insensitive matching, and returns a filtered `ArrayList<Destination>`.

---

### 3. Member 2 Defense Questions (User, Reviews & Favourites Module)
*Assigned Classes: `User`, `Admin`, `Review`, `Favourite`, `UserRepository`, `ReviewRepository`, `FavouriteRepository`, `UserService`, `AuthenticationService`, `ReviewService`, `FavouriteService`*

**Q7: Where did you implement Inheritance and Polymorphism?**
> **Answer:** `Admin.java` inherits from `User.java` using the `extends` keyword (`public class Admin extends User`). It reuses user attributes (`userId`, `username`, `password`, `email`) using `super()`, adds an admin-specific field `department`, and overrides `toString()`. In `UserRepository`, we store both regular users and admins inside a generic `Map<String, User>`, demonstrating runtime polymorphism.

**Q8: How do you prevent duplicate favourites for a user?**
> **Answer:** In `Favourite.java`, we override `equals(Object o)` and `hashCode()` based on both `userId` and `destinationId`. In `FavouriteRepository.java`, we use a `HashSet<Favourite>`. When a user attempts to add an existing destination, `Set.add()` naturally returns `false`, preventing duplicates.

**Q9: How are average star ratings calculated?**
> **Answer:** In `DestinationService.getAverageRating()`, we query all `Review` objects matching the `destinationId` from `ReviewRepository`. We accumulate the ratings (values 1 through 5) and divide by the review count, returning a double formatted to one decimal place.

---

### 4. Member 3 Defense Questions (Travel Planning, Quiz & Utilities Module)
*Assigned Classes: `TravelPlan`, `QuizQuestion`, `QuizResult`, `TravelTip`, `TravelPlanService`, `QuizService`, `RecommendationService`, `FileManager`, `InputValidator`, `DataInitializer`*

**Q10: How does `FileManager.java` handle exceptions and ensure file safety?**
> **Answer:** `FileManager.java` uses Java 7+ **try-with-resources** (`try (BufferedReader reader = new BufferedReader(...))`), which automatically closes file streams even if an `IOException` occurs, preventing memory or resource leaks. It also includes an `ensureFileExists()` method that creates missing folders and files automatically before any read/write attempt.

**Q11: How does the Travel Quiz calculate scores and assign ranks?**
> **Answer:** `QuizService` loops through a `List<QuizQuestion>` and compares the user's selected option index with `QuizQuestion.getCorrectOptionIndex()`. It constructs a `QuizResult` object that computes percentage `((double) score / total) * 100` and assigns a title: Expert Explorer (≥80%), Savvy Traveler (≥60%), or Curious Wanderer.

**Q12: How does `InputValidator` safeguard user data?**
> **Answer:** It uses static helper methods and regular expressions (Regex). For example, `isValidEmail` validates formatting via `Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")`, while `isValidRating` checks `rating >= 1 && rating <= 5`.
