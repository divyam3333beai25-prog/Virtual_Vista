package virtualvista.service;

import virtualvista.model.Review;
import virtualvista.repository.ReviewRepository;
import virtualvista.util.InputValidator;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

/**
 * Service class handling Destination Reviews and Ratings.
 * Demonstrates: Validation, review creation, and repository delegation.
 */
public class ReviewService {
    private final ReviewRepository reviewRepository;

    public ReviewService(ReviewRepository reviewRepository) {
        this.reviewRepository = reviewRepository;
    }

    public boolean submitReview(String userId, String username, String destinationId, int rating, String comment) {
        if (!InputValidator.isValidRating(rating)) {
            System.out.println("[Error] Rating must be an integer between 1 and 5.");
            return false;
        }
        if (comment == null || comment.trim().isEmpty()) {
            System.out.println("[Error] Review comment cannot be empty.");
            return false;
        }

        String revId = "REV-" + UUID.randomUUID().toString().substring(0, 5).toUpperCase();
        String today = LocalDate.now().toString();
        Review review = new Review(revId, userId, username, destinationId, rating, comment.trim(), today);
        reviewRepository.add(review);
        return true;
    }

    public List<Review> getReviewsForDestination(String destinationId) {
        return reviewRepository.findByDestinationId(destinationId);
    }

    public List<Review> getReviewsByUser(String userId) {
        return reviewRepository.findByUserId(userId);
    }

    public List<Review> getAllReviews() {
        return reviewRepository.getAll();
    }
}
