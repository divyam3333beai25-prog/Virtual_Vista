package virtualvista.model;

/**
 * Concrete class representing useful advice and tips for travelers.
 * Demonstrates: Encapsulation and content categorization.
 */
public class TravelTip {
    private String tipId;
    private String title;
    private String content;
    private String category; // e.g., "Budget", "Safety", "Packing", "Culture"

    public TravelTip() {
    }

    public TravelTip(String tipId, String title, String content, String category) {
        this.tipId = tipId;
        this.title = title;
        this.content = content;
        this.category = category;
    }

    public String getTipId() {
        return tipId;
    }

    public void setTipId(String tipId) {
        this.tipId = tipId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    @Override
    public String toString() {
        return "[" + category + "] " + title + ": " + content;
    }
}
