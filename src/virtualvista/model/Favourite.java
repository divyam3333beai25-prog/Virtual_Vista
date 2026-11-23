package virtualvista.model;

import java.util.Objects;

/**
 * Concrete class representing a saved destination for a user.
 * Demonstrates: Overriding equals() and hashCode() to support duplicate prevention in HashSet.
 */
public class Favourite {
    private String favouriteId;
    private String userId;
    private String destinationId;
    private String destinationName;
    private String savedDate;

    public Favourite() {
    }

    public Favourite(String favouriteId, String userId, String destinationId, String destinationName, String savedDate) {
        this.favouriteId = favouriteId;
        this.userId = userId;
        this.destinationId = destinationId;
        this.destinationName = destinationName;
        this.savedDate = savedDate;
    }

    public String getFavouriteId() {
        return favouriteId;
    }

    public void setFavouriteId(String favouriteId) {
        this.favouriteId = favouriteId;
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

    public String getSavedDate() {
        return savedDate;
    }

    public void setSavedDate(String savedDate) {
        this.savedDate = savedDate;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Favourite favourite = (Favourite) o;
        return Objects.equals(userId, favourite.userId) &&
               Objects.equals(destinationId, favourite.destinationId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(userId, destinationId);
    }

    @Override
    public String toString() {
        return "Favourite: " + destinationName + " (Saved on " + savedDate + ")";
    }
}
