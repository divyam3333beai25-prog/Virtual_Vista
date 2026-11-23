package virtualvista.service;

import virtualvista.model.Favourite;
import virtualvista.repository.FavouriteRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

/**
 * Service class handling bookmarking and favourites management.
 * Demonstrates: Set-based duplicate prevention and business logic validation.
 */
public class FavouriteService {
    private final FavouriteRepository favouriteRepository;

    public FavouriteService(FavouriteRepository favouriteRepository) {
        this.favouriteRepository = favouriteRepository;
    }

    public boolean addFavourite(String userId, String destinationId, String destinationName) {
        if (favouriteRepository.isFavourite(userId, destinationId)) {
            return false; // Prevent duplicate
        }
        String favId = "FAV-" + UUID.randomUUID().toString().substring(0, 5).toUpperCase();
        String date = LocalDate.now().toString();
        Favourite favourite = new Favourite(favId, userId, destinationId, destinationName, date);
        return favouriteRepository.add(favourite);
    }

    public boolean removeFavourite(String userId, String destinationId) {
        return favouriteRepository.remove(userId, destinationId);
    }

    public List<Favourite> getUserFavourites(String userId) {
        return favouriteRepository.getByUserId(userId);
    }

    public boolean isFavourite(String userId, String destinationId) {
        return favouriteRepository.isFavourite(userId, destinationId);
    }
}
