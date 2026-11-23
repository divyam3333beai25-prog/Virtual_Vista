package virtualvista.model;

/**
 * Concrete class representing user feedback and rating for a destination.
 * Demonstrates: Validation logic inside setters and encapsulation.
 */
public class Review {
    private String reviewId;
    private String userId;
    private String username;
    private String destinationId;
    private int rating; // 1 to 5
    private String comment;
    private String reviewDate;

    public Review() {
    }

    public Review(String reviewId, String userId, String username, String destinationId,
                  int rating, String comment, String reviewDate) {
        this.reviewId = reviewId;
        this.userId = userId;
        this.username = username;
        this.destinationId = destinationId;
        setRating(rating);
        this.comment = comment;
        this.reviewDate = reviewDate;
    }

    public String getReviewId() {
        return reviewId;
    }

    public void setReviewId(String reviewId) {
        this.reviewId = reviewId;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getDestinationId() {
        return destinationId;
    }

    public void setDestinationId(String destinationId) {
        this.destinationId = destinationId;
    }

    public int getRating() {
        return rating;
    }

    public void setRating(int rating) {
        if (rating < 1) {
            this.rating = 1;
        } else if (rating > 5) {
            this.rating = 5;
        } else {
            this.rating = rating;
        }
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    public String getReviewDate() {
        return reviewDate;
    }

    public void setReviewDate(String reviewDate) {
        this.reviewDate = reviewDate;
    }

    @Override
    public String toString() {
        return "Review by " + username + " [" + rating + "/5 stars]: \"" + comment + "\" (" + reviewDate + ")";
    }
}
