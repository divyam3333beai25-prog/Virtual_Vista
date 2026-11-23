package virtualvista.repository;

import virtualvista.model.Review;
import virtualvista.util.FileManager;

import java.util.ArrayList;
import java.util.List;

/**
 * Repository class managing persistence for destination reviews.
 * Demonstrates: File Handling, ArrayList filtering, and aggregated lookups.
 */
public class ReviewRepository {
    private final String filePath;
    private final List<Review> reviewList;

    public ReviewRepository(String filePath) {
        this.filePath = filePath;
        this.reviewList = new ArrayList<>();
        loadFromFile();
    }

    public synchronized void loadFromFile() {
        reviewList.clear();
        List<String> lines = FileManager.readLines(filePath);
        for (String line : lines) {
            try {
                // Format: reviewId|userId|username|destinationId|rating|comment|reviewDate
                String[] parts = line.split("\\|", -1);
                if (parts.length >= 7) {
                    Review rev = new Review(
                        parts[0], parts[1], parts[2], parts[3],
                        Integer.parseInt(parts[4]), parts[5], parts[6]
                    );
                    reviewList.add(rev);
                }
            } catch (Exception e) {
                System.err.println("[ReviewRepository] Error parsing line: " + line);
            }
        }
    }

    public synchronized void saveToFile() {
        List<String> lines = new ArrayList<>();
        for (Review r : reviewList) {
            String line = r.getReviewId() + "|" +
                          r.getUserId() + "|" +
                          r.getUsername() + "|" +
                          r.getDestinationId() + "|" +
                          r.getRating() + "|" +
                          r.getComment() + "|" +
                          r.getReviewDate();
            lines.add(line);
        }
        FileManager.writeAllLines(filePath, lines);
    }

    public List<Review> getAll() {
        return new ArrayList<>(reviewList);
    }

    public List<Review> findByDestinationId(String destinationId) {
        List<Review> filtered = new ArrayList<>();
        for (Review r : reviewList) {
            if (r.getDestinationId().equalsIgnoreCase(destinationId)) {
                filtered.add(r);
            }
        }
        return filtered;
    }

    public List<Review> findByUserId(String userId) {
        List<Review> filtered = new ArrayList<>();
        for (Review r : reviewList) {
            if (r.getUserId().equalsIgnoreCase(userId)) {
                filtered.add(r);
            }
        }
        return filtered;
    }

    public void add(Review review) {
        reviewList.add(review);
        saveToFile();
    }

    public int count() {
        return reviewList.size();
    }
}
