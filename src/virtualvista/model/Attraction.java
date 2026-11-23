package virtualvista.model;

/**
 * Concrete class representing a specific attraction or landmark within a destination.
 * Demonstrates: Composition when referenced inside Destination.
 */
public class Attraction {
    private String attractionId;
    private String name;
    private String type; // e.g., "Monument", "Museum", "Theme Park", "Nature"
    private double entryFee;

    public Attraction() {
    }

    public Attraction(String attractionId, String name, String type, double entryFee) {
        this.attractionId = attractionId;
        this.name = name;
        this.type = type;
        this.entryFee = entryFee;
    }

    public String getAttractionId() {
        return attractionId;
    }

    public void setAttractionId(String attractionId) {
        this.attractionId = attractionId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public double getEntryFee() {
        return entryFee;
    }

    public void setEntryFee(double entryFee) {
        this.entryFee = entryFee;
    }

    @Override
    public String toString() {
        return name + " [" + type + " - ₹" + entryFee + "]";
    }
}
