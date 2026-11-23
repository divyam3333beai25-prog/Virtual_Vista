package virtualvista.service;

import virtualvista.model.Destination;
import virtualvista.model.TravelTip;
import virtualvista.repository.DestinationRepository;
import virtualvista.util.DataInitializer;

import java.util.ArrayList;
import java.util.List;

/**
 * Service class offering intelligent destination recommendations and travel tips.
 * Demonstrates: Filter heuristics and business logic suggestions.
 */
public class RecommendationService {
    private final DestinationRepository destinationRepository;
    private final List<TravelTip> tips;

    public RecommendationService(DestinationRepository destinationRepository) {
        this.destinationRepository = destinationRepository;
        this.tips = new ArrayList<>(DataInitializer.getDefaultTravelTips());
    }

    public List<Destination> getRecommendations(String category, double maxBudget) {
        List<Destination> recommendations = new ArrayList<>();
        for (Destination d : destinationRepository.getAll()) {
            boolean matchesCategory = (category == null || category.trim().equalsIgnoreCase("ALL") ||
                                       d.getCategory().equalsIgnoreCase(category.trim()));
            boolean matchesBudget = (maxBudget <= 0.0 || d.getEstimatedBudget() <= maxBudget);

            if (matchesCategory && matchesBudget) {
                recommendations.add(d);
            }
        }
        return recommendations;
    }

    public List<TravelTip> getAllTips() {
        return new ArrayList<>(tips);
    }

    public List<TravelTip> getTipsByCategory(String category) {
        List<TravelTip> filtered = new ArrayList<>();
        for (TravelTip t : tips) {
            if (t.getCategory().equalsIgnoreCase(category)) {
                filtered.add(t);
            }
        }
        return filtered;
    }
}
