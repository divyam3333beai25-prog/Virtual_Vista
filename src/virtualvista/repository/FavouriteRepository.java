package virtualvista.repository;

import virtualvista.model.Favourite;
import virtualvista.util.FileManager;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Repository class managing persistence for user's favourite destinations.
 * Demonstrates: Collections Framework (HashSet for duplicate prevention, ArrayList for ordering).
 */
public class FavouriteRepository {
    private final String filePath;
    private final Set<Favourite> favouriteSet;

    public FavouriteRepository(String filePath) {
        this.filePath = filePath;
        this.favouriteSet = new HashSet<>();
        loadFromFile();
    }

    public synchronized void loadFromFile() {
        favouriteSet.clear();
        List<String> lines = FileManager.readLines(filePath);
        for (String line : lines) {
            try {
                // Format: favouriteId|userId|destinationId|destinationName|savedDate
                String[] parts = line.split("\\|", -1);
                if (parts.length >= 5) {
                    Favourite fav = new Favourite(parts[0], parts[1], parts[2], parts[3], parts[4]);
                    favouriteSet.add(fav);
                }
            } catch (Exception e) {
                System.err.println("[FavouriteRepository] Error parsing line: " + line);
            }
        }
    }

    public synchronized void saveToFile() {
        List<String> lines = new ArrayList<>();
        for (Favourite f : favouriteSet) {
            String line = f.getFavouriteId() + "|" +
                          f.getUserId() + "|" +
                          f.getDestinationId() + "|" +
                          f.getDestinationName() + "|" +
                          f.getSavedDate();
            lines.add(line);
        }
        FileManager.writeAllLines(filePath, lines);
    }

    public List<Favourite> getByUserId(String userId) {
        List<Favourite> list = new ArrayList<>();
        for (Favourite f : favouriteSet) {
            if (f.getUserId().equalsIgnoreCase(userId)) {
                list.add(f);
            }
        }
        return list;
    }

    public boolean add(Favourite favourite) {
        if (favouriteSet.add(favourite)) {
            saveToFile();
            return true;
        }
        return false; // Already present in HashSet
    }

    public boolean remove(String userId, String destinationId) {
        Favourite target = null;
        for (Favourite f : favouriteSet) {
            if (f.getUserId().equalsIgnoreCase(userId) && f.getDestinationId().equalsIgnoreCase(destinationId)) {
                target = f;
                break;
            }
        }
        if (target != null) {
            favouriteSet.remove(target);
            saveToFile();
            return true;
        }
        return false;
    }

    public boolean isFavourite(String userId, String destinationId) {
        for (Favourite f : favouriteSet) {
            if (f.getUserId().equalsIgnoreCase(userId) && f.getDestinationId().equalsIgnoreCase(destinationId)) {
                return true;
            }
        }
        return false;
    }

    public int count() {
        return favouriteSet.size();
    }
}
