package virtualvista.model;

/**
 * Concrete class representing a customized user itinerary/travel plan.
 * Demonstrates: Encapsulation and financial calculation support.
 */
public class TravelPlan {
    private String planId;
    private String userId;
    private String destinationId;
    private String destinationName;
    private String startDate;
    private String endDate;
    private int numberOfTravelers;
    private double estimatedBudget;
    private String notes;

    public TravelPlan() {
    }

    public TravelPlan(String planId, String userId, String destinationId, String destinationName,
                      String startDate, String endDate, int numberOfTravelers, double estimatedBudget, String notes) {
        this.planId = planId;
        this.userId = userId;
        this.destinationId = destinationId;
        this.destinationName = destinationName;
        this.startDate = startDate;
        this.endDate = endDate;
        this.numberOfTravelers = numberOfTravelers;
        this.estimatedBudget = estimatedBudget;
        this.notes = notes;
    }

    public String getPlanId() {
        return planId;
    }

    public void setPlanId(String planId) {
        this.planId = planId;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getDestinationId() {
        return destinationId;
    }

    public void setDestinationId(String destinationId) {
        this.destinationId = destinationId;
    }

    public String getDestinationName() {
        return destinationName;
    }

    public void setDestinationName(String destinationName) {
        this.destinationName = destinationName;
    }

    public String getStartDate() {
        return startDate;
    }

    public void setStartDate(String startDate) {
        this.startDate = startDate;
    }

    public String getEndDate() {
        return endDate;
    }

    public void setEndDate(String endDate) {
        this.endDate = endDate;
    }

    public int getNumberOfTravelers() {
        return numberOfTravelers;
    }

    public void setNumberOfTravelers(int numberOfTravelers) {
        this.numberOfTravelers = numberOfTravelers;
    }

    public double getEstimatedBudget() {
        return estimatedBudget;
    }

    public void setEstimatedBudget(double estimatedBudget) {
        this.estimatedBudget = estimatedBudget;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    @Override
    public String toString() {
        return String.format("Trip to %s | %s to %s | Travelers: %d | Budget: ₹%.0f",
                destinationName, startDate, endDate, numberOfTravelers, estimatedBudget);
    }
}
