package virtualvista.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Destination class representing a tourist location.
 * Demonstrates: Composition (contains Attractions), Collections (List/ArrayList), and Object overrides.
 */
public class Destination {
    private String destinationId;
    private String name;
    private String country;
    private String city;
    private String description;
    private String category; // e.g. "Heritage", "Beach", "Mountain", "Urban"
    private double estimatedBudget; // in INR
    private String bestTimeToVisit;
    private List<Attraction> attractions;

    public Destination() {
        this.attractions = new ArrayList<>();
    }

    public Destination(String destinationId, String name, String country, String city,
                       String description, String category, double estimatedBudget, String bestTimeToVisit) {
        this.destinationId = destinationId;
        this.name = name;
        this.country = country;
        this.city = city;
        this.description = description;
        this.category = category;
        this.estimatedBudget = estimatedBudget;
        this.bestTimeToVisit = bestTimeToVisit;
        this.attractions = new ArrayList<>();
    }

    public String getDestinationId() {
        return destinationId;
    }

    public void setDestinationId(String destinationId) {
        this.destinationId = destinationId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public double getEstimatedBudget() {
        return estimatedBudget;
    }

    public void setEstimatedBudget(double estimatedBudget) {
        this.estimatedBudget = estimatedBudget;
    }

    public String getBestTimeToVisit() {
        return bestTimeToVisit;
    }

    public void setBestTimeToVisit(String bestTimeToVisit) {
        this.bestTimeToVisit = bestTimeToVisit;
    }

    public List<Attraction> getAttractions() {
        return attractions;
    }

    public void setAttractions(List<Attraction> attractions) {
        this.attractions = attractions;
    }

    public void addAttraction(Attraction attraction) {
        if (this.attractions == null) {
            this.attractions = new ArrayList<>();
        }
        this.attractions.add(attraction);
    }

    @Override
    public String toString() {
        return String.format("%s (%s, %s) [%s] - Budget: ₹%.0f", name, city, country, category, estimatedBudget);
    }
}
