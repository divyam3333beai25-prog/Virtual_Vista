package virtualvista.util;

import virtualvista.model.*;
import virtualvista.repository.DestinationRepository;
import virtualvista.repository.UserRepository;
import virtualvista.repository.ReviewRepository;

import java.util.ArrayList;
import java.util.List;

/**
 * Concrete utility class that populates default realistic tourism data
 * (Destinations, Users, Quizzes, Tips) if files are initially empty.
 * Demonstrates: Seeding collections, robust defaults, and college demo readiness.
 */
public class DataInitializer {

    public static void initializeDataIfEmpty(DestinationRepository destRepo, UserRepository userRepo, ReviewRepository revRepo) {
        // 1. Seed Users if empty
        if (userRepo.count() == 0) {
            Admin admin = new Admin("U100", "admin", "admin123", "admin@virtualvista.com", "Tourism Operations");
            User user1 = new User("U101", "rahul", "rahul123", "rahul@gmail.com", "USER");
            User user2 = new User("U102", "priya", "priya123", "priya@gmail.com", "USER");
            userRepo.add(admin);
            userRepo.add(user1);
            userRepo.add(user2);
        }

        // 2. Seed Destinations if empty (Mandatory: Paris, London, New York, Tokyo, Bali, Switzerland, Jaipur, Manali, Goa, Kashmir)
        if (destRepo.count() == 0) {
            // Paris
            Destination d1 = new Destination("D101", "Paris", "France", "Paris",
                    "The City of Light, famous for world-class art, culinary wonders, and romantic monuments.",
                    "Heritage", 185000.0, "April to October");
            d1.addAttraction(new Attraction("A1", "Eiffel Tower", "Monument", 2500.0));
            d1.addAttraction(new Attraction("A2", "Louvre Museum", "Museum", 1800.0));
            destRepo.add(d1);

            // London
            Destination d2 = new Destination("D102", "London", "United Kingdom", "London",
                    "A timeless royal metropolis bustling with royal palaces, historic riverways, and West End theatre.",
                    "Heritage", 195000.0, "May to September");
            d2.addAttraction(new Attraction("A3", "Big Ben & Westminster", "Monument", 1500.0));
            d2.addAttraction(new Attraction("A4", "London Eye", "Landmark", 3000.0));
            destRepo.add(d2);

            // New York
            Destination d3 = new Destination("D103", "New York", "USA", "New York City",
                    "The vibrant Big Apple renowned for soaring skyscrapers, Broadway, and diverse global cultures.",
                    "Urban", 220000.0, "September to November");
            d3.addAttraction(new Attraction("A5", "Statue of Liberty", "Monument", 2200.0));
            d3.addAttraction(new Attraction("A6", "Central Park", "Park", 0.0));
            destRepo.add(d3);

            // Tokyo
            Destination d4 = new Destination("D104", "Tokyo", "Japan", "Tokyo",
                    "An electric fusion of ultramodern neon skyscrapers and serene ancient Shinto shrines.",
                    "Urban", 175000.0, "March to May (Cherry Blossom)");
            d4.addAttraction(new Attraction("A7", "Senso-ji Temple", "Temple", 0.0));
            d4.addAttraction(new Attraction("A8", "Tokyo Skytree", "Observation Deck", 2400.0));
            destRepo.add(d4);

            // Bali
            Destination d5 = new Destination("D105", "Bali", "Indonesia", "Denpasar",
                    "Tropical paradise blessed with lush terraced rice paddies, serene beaches, and vibrant coral reefs.",
                    "Beach", 65000.0, "April to October");
            d5.addAttraction(new Attraction("A9", "Tanah Lot Temple", "Temple", 400.0));
            d5.addAttraction(new Attraction("A10", "Ubud Monkey Forest", "Nature", 500.0));
            destRepo.add(d5);

            // Switzerland
            Destination d6 = new Destination("D106", "Switzerland", "Switzerland", "Interlaken",
                    "Majestic alpine wonderland featuring pristine lakes, snow-clad peaks, and scenic cogwheel railways.",
                    "Mountain", 240000.0, "June to August / Dec to Feb");
            d6.addAttraction(new Attraction("A11", "Jungfraujoch - Top of Europe", "Mountain", 12000.0));
            d6.addAttraction(new Attraction("A12", "Lake Brienz Cruise", "Boat Tour", 3500.0));
            destRepo.add(d6);

            // Jaipur
            Destination d7 = new Destination("D107", "Jaipur", "India", "Jaipur",
                    "The legendary Pink City of Rajasthan, steeped in majestic Rajput forts, palaces, and vibrant bazaars.",
                    "Heritage", 22000.0, "October to March");
            d7.addAttraction(new Attraction("A13", "Amber Fort", "Fort", 500.0));
            d7.addAttraction(new Attraction("A14", "Hawa Mahal", "Palace", 200.0));
            destRepo.add(d7);

            // Manali
            Destination d8 = new Destination("D108", "Manali", "India", "Manali",
                    "A scenic Himalayan hill retreat surrounded by towering deodar forests, Rohtang Pass snow, and adventure sports.",
                    "Mountain", 18000.0, "October to June");
            d8.addAttraction(new Attraction("A15", "Solang Valley", "Adventure Spot", 1500.0));
            d8.addAttraction(new Attraction("A16", "Hadimba Temple", "Temple", 50.0));
            destRepo.add(d8);

            // Goa
            Destination d9 = new Destination("D109", "Goa", "India", "Panaji",
                    "India's sun-soaked beach destination renowned for golden sands, Portuguese architecture, and nightlife.",
                    "Beach", 25000.0, "November to February");
            d9.addAttraction(new Attraction("A17", "Calangute & Baga Beaches", "Beach", 0.0));
            d9.addAttraction(new Attraction("A18", "Basilica of Bom Jesus", "Church", 0.0));
            destRepo.add(d9);

            // Kashmir
            Destination d10 = new Destination("D110", "Kashmir", "India", "Srinagar",
                    "The Paradise on Earth, adorned with tranquil Dal Lake Shikaras, Mughal gardens, and snow peaks in Gulmarg.",
                    "Mountain", 32000.0, "March to October");
            d10.addAttraction(new Attraction("A19", "Dal Lake Shikara Ride", "Boat", 800.0));
            d10.addAttraction(new Attraction("A20", "Gulmarg Gondola", "Cable Car", 1800.0));
            destRepo.add(d10);
        }

        // 3. Seed Reviews if empty
        if (revRepo.count() == 0) {
            revRepo.add(new Review("REV1", "U101", "rahul", "D101", 5, "The Eiffel Tower at sunset was absolutely magical!", "2026-05-15"));
            revRepo.add(new Review("REV2", "U102", "priya", "D109", 5, "Goa is full of relaxing energy and great seafood.", "2026-08-20"));
            revRepo.add(new Review("REV3", "U101", "rahul", "D107", 4, "Amer Fort has incredible historical architecture.", "2026-09-10"));
            revRepo.add(new Review("REV4", "U102", "priya", "D106", 5, "Switzerland train rides through the Alps are unmatched.", "2026-10-02"));
        }
    }

    public static List<DestinationCategory> getDefaultCategories() {
        List<DestinationCategory> categories = new ArrayList<>();
        categories.add(new DestinationCategory("CAT1", "Heritage", "Historical landmarks, forts, monuments, and UNESCO sites"));
        categories.add(new DestinationCategory("CAT2", "Beach", "Sun, sand, ocean activities, and tropical relaxation"));
        categories.add(new DestinationCategory("CAT3", "Mountain", "Alpine vistas, snowscapes, hiking, and hill stations"));
        categories.add(new DestinationCategory("CAT4", "Urban", "Metropolitan skylines, shopping, dining, and world entertainment"));
        return categories;
    }

    public static List<QuizQuestion> getDefaultQuizQuestions() {
        List<QuizQuestion> questions = new ArrayList<>();

        List<String> opt1 = new ArrayList<>();
        opt1.add("Eiffel Tower");
        opt1.add("Colosseum");
        opt1.add("Big Ben");
        opt1.add("Leaning Tower of Pisa");
        questions.add(new QuizQuestion("Q1", "Which famous landmark is located on the Champ de Mars in Paris, France?", opt1, 0, "The Eiffel Tower was constructed for the 1889 World's Fair."));

        List<String> opt2 = new ArrayList<>();
        opt2.add("Udaipur");
        opt2.add("Jaipur");
        opt2.add("Jodhpur");
        opt2.add("Bikaner");
        questions.add(new QuizQuestion("Q2", "Which historic city in India is widely known as the 'Pink City'?", opt2, 1, "Jaipur was painted pink in 1876 to welcome Prince Albert."));

        List<String> opt3 = new ArrayList<>();
        opt3.add("Bangkok");
        opt3.add("Phuket");
        opt3.add("Bali");
        opt3.add("Langkawi");
        questions.add(new QuizQuestion("Q3", "Tanah Lot and Ubud Rice Terraces are premier tourist attractions in which island province?", opt3, 2, "Bali is Indonesia's most famous island destination."));

        List<String> opt4 = new ArrayList<>();
        opt4.add("Mount Fuji");
        opt4.add("The Matterhorn");
        opt4.add("Jungfraujoch");
        opt4.add("Mont Blanc");
        questions.add(new QuizQuestion("Q4", "Which railway station in Switzerland is famously known as the 'Top of Europe'?", opt4, 2, "Jungfraujoch is Europe's highest railway station at 3,454m altitude."));

        List<String> opt5 = new ArrayList<>();
        opt5.add("Venice");
        opt5.add("London");
        opt5.add("New York");
        opt5.add("Amsterdam");
        questions.add(new QuizQuestion("Q5", "In which bustling world city can you visit Central Park, Times Square, and Broadway?", opt5, 2, "New York City's Manhattan houses these world-famous destinations."));

        return questions;
    }

    public static List<TravelTip> getDefaultTravelTips() {
        List<TravelTip> tips = new ArrayList<>();
        tips.add(new TravelTip("T1", "Local Travel Passes", "Purchase multi-day transit passes in major cities like Tokyo and London to save up to 40% on transport.", "Budget"));
        tips.add(new TravelTip("T2", "Off-Season Exploration", "Visiting destinations like Paris or Kashmir in shoulder months avoids heavy crowds and expensive lodging.", "Planning"));
        tips.add(new TravelTip("T3", "Emergency Digital Copies", "Always email yourself scanned PDF copies of passports, visas, and ID cards before international departures.", "Safety"));
        tips.add(new TravelTip("T4", "Respect Sacred Spaces", "When entering temples in Bali and Jaipur, ensure shoulders and knees are covered appropriately.", "Culture"));
        return tips;
    }
}
