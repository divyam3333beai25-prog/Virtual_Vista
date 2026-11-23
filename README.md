# VirtualVista – Virtual Tourism Management System (Java)

A modular, object-oriented desktop tourism management application built for 2nd Year Computer Science Engineering students (Programming in Java).

---

## 📌 Project Overview
- **Problem Statement:** Planning tourism trips is often fragmented. Users struggle with disorganized destination details, lack a consolidated place to curate favourites and custom itineraries, and cannot easily test their cultural knowledge or browse genuine ratings.
- **Solution:** VirtualVista provides a unified, user-friendly system to explore 10 world-renowned destinations, filter by categories and budget, manage bookmarked favourites, log ratings, build itineraries, and take an interactive cultural quiz with permanent local file persistence.
- **Target Audience:** Students, tourists, and travel enthusiasts.

---

## 🏛 Architecture & 30-Class Inventory

The project strictly follows standard separation of concerns across 5 packages, containing **30 distinct concrete Java classes**:

### 1. `virtualvista.app` (3 Classes)
1. `Main.java` - Application entry point; initializes repositories, services, seeders, and hands over to the controller.
2. `AppController.java` - Central controller orchestrating business operations, authorization checks, and screen flows.
3. `MenuHandler.java` - Formats interactive menus, captures and sanitizes console inputs, and handles error recovery.

### 2. `virtualvista.model` (11 Classes)
4. `User.java` - Base user account entity (`userId`, `username`, `password`, `email`, `role`).
5. `Admin.java` - Specialized user inheriting from `User` with administrative privilege (`extends User`).
6. `Destination.java` - Core tourist location model (`destinationId`, `name`, `city`, `country`, `category`, `budget`, `attractions`).
7. `Attraction.java` - Specific tourist spot inside a destination (`name`, `type`, `entryFee`).
8. `DestinationCategory.java` - Concrete category entity (`categoryId`, `categoryName`, `description`).
9. `Review.java` - User feedback record with star rating (1–5) and remarks.
10. `Favourite.java` - User bookmark linking user ID and destination ID; implements `equals()` & `hashCode()`.
11. `TravelPlan.java` - Custom trip itinerary model (`startDate`, `endDate`, `travelers`, `budget`, `notes`).
12. `QuizQuestion.java` - Multiple-choice trivia question with answer key and explanation.
13. `QuizResult.java` - User scorecard with percentage calculation and rank badge.
14. `TravelTip.java` - Helpful travel advice model with categorization.

### 3. `virtualvista.service` (9 Classes)
15. `UserService.java` - Handles user registration, lookup, and duplicate username prevention.
16. `AuthenticationService.java` - Manages user login, session state, and logout.
17. `DestinationService.java` - Coordinates destination queries, average ratings, and admin destination additions.
18. `SearchService.java` - Implements search by name, country, budget ceiling, and category.
19. `FavouriteService.java` - Manages duplicate-free bookmarks.
20. `ReviewService.java` - Submits and aggregates destination reviews.
21. `TravelPlanService.java` - Creates, lists, and deletes custom user itineraries.
22. `QuizService.java` - Evaluates quiz answers, tracks user scores, and computes performance.
23. `RecommendationService.java` - Suggests destinations matching user interests and budget constraints.

### 4. `virtualvista.repository` (4 Classes)
24. `DestinationRepository.java` - In-memory store synced with `data/destinations.txt`.
25. `UserRepository.java` - In-memory store synced with `data/users.txt`.
26. `ReviewRepository.java` - In-memory store synced with `data/reviews.txt`.
27. `FavouriteRepository.java` - In-memory `HashSet` store synced with `data/favourites.txt`.

### 5. `virtualvista.util` (3 Classes)
28. `FileManager.java` - Reusable text file reader/writer with `BufferedReader`/`BufferedWriter` and `try-with-resources`.
29. `InputValidator.java` - Static validation routines (regex email validation, password length, rating ranges).
30. `DataInitializer.java` - Automatically seeds 10 realistic destinations, admin/users, quizzes, and reviews on first run.

---

## 👥 Three-Member Module Division

| Member | Assigned Package / Classes | Key Viva Responsibilities |
|---|---|---|
| **Member 1** | `app` + Destination models & services (`Main`, `AppController`, `MenuHandler`, `Destination`, `Attraction`, `DestinationCategory`, `DestinationRepository`, `DestinationService`, `SearchService`) | Application entry point, menu-driven UI loop, destination models, searching & filtering algorithms. |
| **Member 2** | `model` (User/Auth/Reviews/Favourites) + Repositories & Services (`User`, `Admin`, `Review`, `Favourite`, `UserRepository`, `ReviewRepository`, `FavouriteRepository`, `UserService`, `AuthenticationService`, `ReviewService`, `FavouriteService`) | OOP Inheritance (`Admin extends User`), session login/logout, duplicate-free favourites (`HashSet`), and review rating aggregation. |
| **Member 3** | Travel Planning, Quiz & Utilities (`TravelPlan`, `QuizQuestion`, `QuizResult`, `TravelTip`, `TravelPlanService`, `QuizService`, `RecommendationService`, `FileManager`, `InputValidator`, `DataInitializer`) | Travel itinerary planner, interactive trivia engine, file I/O persistence (`BufferedReader`/`BufferedWriter`), input validation regex. |

---

## 🚀 How to Compile and Run

### Option 1: Using the provided Windows scripts
- Double click or run in terminal: `compile.bat`
- Run application: `run.bat`

### Option 2: Using standard terminal commands
```bash
# Move into the project directory
cd c:\Virtual_Vista

# Compile all classes into bin directory
javac -d bin src/virtualvista/model/*.java src/virtualvista/util/*.java src/virtualvista/repository/*.java src/virtualvista/service/*.java src/virtualvista/app/*.java

# Run application
java -cp bin virtualvista.app.Main
```

### Pre-configured Login Credentials for Demo:
- **Admin Account:** Username: `admin` | Password: `admin123`
- **User Account 1:** Username: `rahul` | Password: `rahul123`
- **User Account 2:** Username: `priya` | Password: `priya123`
