package virtualvista.model;

/**
 * Concrete class representing a category of destinations (e.g., Beach, Heritage, Adventure).
 * Demonstrates: Encapsulation and Data modeling.
 */
public class DestinationCategory {
    private String categoryId;
    private String categoryName;
    private String description;

    public DestinationCategory() {
    }

    public DestinationCategory(String categoryId, String categoryName, String description) {
        this.categoryId = categoryId;
        this.categoryName = categoryName;
        this.description = description;
    }

    public String getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(String categoryId) {
        this.categoryId = categoryId;
    }

    public String getCategoryName() {
        return categoryName;
    }

    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    @Override
    public String toString() {
        return categoryName + " (" + description + ")";
    }
}
