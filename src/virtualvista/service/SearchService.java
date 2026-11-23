package virtualvista.service;

import virtualvista.model.Destination;
import virtualvista.repository.DestinationRepository;

import java.util.ArrayList;
import java.util.List;

/**
 * Service class handling search and multi-criteria filtering for destinations.
 * Demonstrates: Search algorithms, filtering logic, and Case-Insensitive String matching.
 */
public class SearchService {
    private final DestinationRepository destinationRepository;

    public SearchService(DestinationRepository destinationRepository) {
        this.destinationRepository = destinationRepository;
    }

    public List<Destination> searchByName(String keyword) {
        List<Destination> results = new ArrayList<>();
        if (keyword == null || keyword.trim().isEmpty()) return results;

        String query = keyword.trim().toLowerCase();
        for (Destination d : destinationRepository.getAll()) {
            if (d.getName().toLowerCase().contains(query) || d.getCity().toLowerCase().contains(query)) {
                results.add(d);
            }
        }
        return results;
    }

    public List<Destination> searchByCountry(String country) {
        List<Destination> results = new ArrayList<>();
        if (country == null || country.trim().isEmpty()) return results;

        String query = country.trim().toLowerCase();
        for (Destination d : destinationRepository.getAll()) {
            if (d.getCountry().toLowerCase().contains(query)) {
                results.add(d);
            }
        }
        return results;
    }

    public List<Destination> filterByCategory(String category) {
        List<Destination> results = new ArrayList<>();
        if (category == null || category.trim().isEmpty()) return results;

        String query = category.trim().toLowerCase();
        for (Destination d : destinationRepository.getAll()) {
            if (d.getCategory().toLowerCase().equalsIgnoreCase(query)) {
                results.add(d);
            }
        }
        return results;
    }

    public List<Destination> filterByMaxBudget(double maxBudget) {
        List<Destination> results = new ArrayList<>();
        for (Destination d : destinationRepository.getAll()) {
            if (d.getEstimatedBudget() <= maxBudget) {
                results.add(d);
            }
        }
        return results;
    }
}
