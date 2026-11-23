package virtualvista.repository;

import virtualvista.model.Destination;
import virtualvista.model.Attraction;
import virtualvista.util.FileManager;

import java.util.*;

/**
 * Repository class managing persistence for Tourist Destinations.
 * Demonstrates: File Handling, Collections (ArrayList, HashMap), String splitting/formatting, Exception Handling.
 */
public class DestinationRepository {
    private final String filePath;
    private final Map<String, Destination> destinationMap; // Key: destinationId

    public DestinationRepository(String filePath) {
        this.filePath = filePath;
        this.destinationMap = new LinkedHashMap<>();
        loadFromFile();
    }

    public synchronized void loadFromFile() {
        destinationMap.clear();
        List<String> lines = FileManager.readLines(filePath);
        for (String line : lines) {
            try {
                // Format: id|name|country|city|description|category|budget|bestTime|attractions(name~type~fee;...)
                String[] parts = line.split("\\|", -1);
                if (parts.length >= 8) {
                    String id = parts[0];
                    String name = parts[1];
                    String country = parts[2];
                    String city = parts[3];
                    String desc = parts[4];
                    String cat = parts[5];
                    double budget = Double.parseDouble(parts[6]);
                    String bestTime = parts[7];

                    Destination dest = new Destination(id, name, country, city, desc, cat, budget, bestTime);

                    if (parts.length > 8 && !parts[8].isEmpty()) {
                        String[] attrTokens = parts[8].split(";");
                        int attrCounter = 1;
                        for (String attrToken : attrTokens) {
                            String[] sub = attrToken.split("~");
                            if (sub.length >= 3) {
                                String aName = sub[0];
                                String aType = sub[1];
                                double aFee = Double.parseDouble(sub[2]);
                                dest.addAttraction(new Attraction("ATTR-" + id + "-" + attrCounter++, aName, aType, aFee));
                            }
                        }
                    }
                    destinationMap.put(id, dest);
                }
            } catch (Exception e) {
                System.err.println("[DestinationRepository] Skipping malformed line: " + line);
            }
        }
    }

    public synchronized void saveToFile() {
        List<String> lines = new ArrayList<>();
        for (Destination d : destinationMap.values()) {
            StringBuilder sb = new StringBuilder();
            sb.append(d.getDestinationId()).append("|")
              .append(d.getName()).append("|")
              .append(d.getCountry()).append("|")
              .append(d.getCity()).append("|")
              .append(d.getDescription()).append("|")
              .append(d.getCategory()).append("|")
              .append(d.getEstimatedBudget()).append("|")
              .append(d.getBestTimeToVisit()).append("|");

            List<Attraction> attrs = d.getAttractions();
            if (attrs != null && !attrs.isEmpty()) {
                List<String> attrStrings = new ArrayList<>();
                for (Attraction a : attrs) {
                    attrStrings.add(a.getName() + "~" + a.getType() + "~" + a.getEntryFee());
                }
                sb.append(String.join(";", attrStrings));
            }
            lines.add(sb.toString());
        }
        FileManager.writeAllLines(filePath, lines);
    }

    public List<Destination> getAll() {
        return new ArrayList<>(destinationMap.values());
    }

    public Destination findById(String id) {
        if (id == null) return null;
        return destinationMap.get(id);
    }

    public void add(Destination destination) {
        destinationMap.put(destination.getDestinationId(), destination);
        saveToFile();
    }

    public boolean update(Destination destination) {
        if (destinationMap.containsKey(destination.getDestinationId())) {
            destinationMap.put(destination.getDestinationId(), destination);
            saveToFile();
            return true;
        }
        return false;
    }

    public boolean delete(String id) {
        if (destinationMap.remove(id) != null) {
            saveToFile();
            return true;
        }
        return false;
    }

    public int count() {
        return destinationMap.size();
    }
}
