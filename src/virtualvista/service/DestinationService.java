package virtualvista.service;

import virtualvista.model.Destination;
import virtualvista.repository.DestinationRepository;
import virtualvista.repository.ReviewRepository;
import virtualvista.model.Review;

import java.util.List;

/**
 * Service class handling Destination domain business logic.
 * Demonstrates: Aggregated computations (average rating), repository orchestration.
 */
public class DestinationService {
    private final DestinationRepository destinationRepository;
    private final ReviewRepository reviewRepository;

    public DestinationService(DestinationRepository destinationRepository, ReviewRepository reviewRepository) {
        this.destinationRepository = destinationRepository;
        this.reviewRepository = reviewRepository;
    }

    public List<Destination> getAllDestinations() {
        return destinationRepository.getAll();
    }

    public Destination getDestinationById(String id) {
        return destinationRepository.findById(id);
    }

    public double getAverageRating(String destinationId) {
        List<Review> reviews = reviewRepository.findByDestinationId(destinationId);
        if (reviews.isEmpty()) {
            return 0.0;
        }
        double sum = 0.0;
        for (Review r : reviews) {
            sum += r.getRating();
        }
        return sum / reviews.size();
    }

    public int getReviewCount(String destinationId) {
        return reviewRepository.findByDestinationId(destinationId).size();
    }

    public void addDestination(Destination destination) {
        destinationRepository.add(destination);
    }

    public boolean updateDestination(Destination destination) {
        return destinationRepository.update(destination);
    }

    public boolean deleteDestination(String id) {
        return destinationRepository.delete(id);
    }
}
