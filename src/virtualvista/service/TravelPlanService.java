package virtualvista.service;

import virtualvista.model.TravelPlan;
import virtualvista.util.FileManager;
import virtualvista.util.InputValidator;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * Service class handling Itinerary and Travel Plan management.
 * Demonstrates: File persistence for plans, CRUD actions, and parameter verification.
 */
public class TravelPlanService {
    private final String filePath;
    private final List<TravelPlan> planList;

    public TravelPlanService(String filePath) {
        this.filePath = filePath;
        this.planList = new ArrayList<>();
        loadFromFile();
    }

    public synchronized void loadFromFile() {
        planList.clear();
        List<String> lines = FileManager.readLines(filePath);
        for (String line : lines) {
            try {
                // Format: planId|userId|destinationId|destinationName|startDate|endDate|travelers|budget|notes
                String[] parts = line.split("\\|", -1);
                if (parts.length >= 9) {
                    TravelPlan plan = new TravelPlan(
                        parts[0], parts[1], parts[2], parts[3],
                        parts[4], parts[5],
                        Integer.parseInt(parts[6]),
                        Double.parseDouble(parts[7]),
                        parts[8]
                    );
                    planList.add(plan);
                }
            } catch (Exception e) {
                System.err.println("[TravelPlanService] Error reading plan line: " + line);
            }
        }
    }

    public synchronized void saveToFile() {
        List<String> lines = new ArrayList<>();
        for (TravelPlan p : planList) {
            String line = p.getPlanId() + "|" +
                          p.getUserId() + "|" +
                          p.getDestinationId() + "|" +
                          p.getDestinationName() + "|" +
                          p.getStartDate() + "|" +
                          p.getEndDate() + "|" +
                          p.getNumberOfTravelers() + "|" +
                          p.getEstimatedBudget() + "|" +
                          p.getNotes();
            lines.add(line);
        }
        FileManager.writeAllLines(filePath, lines);
    }

    public boolean createTravelPlan(String userId, String destinationId, String destinationName,
                                   String startDate, String endDate, int travelers, double budget, String notes) {
        if (!InputValidator.isValidDateFormat(startDate) || !InputValidator.isValidDateFormat(endDate)) {
            System.out.println("[Error] Dates must follow the YYYY-MM-DD format (e.g., 2026-12-15).");
            return false;
        }
        if (travelers < 1) {
            System.out.println("[Error] Number of travelers must be at least 1.");
            return false;
        }
        if (!InputValidator.isValidBudget(budget)) {
            System.out.println("[Error] Budget must be a positive number.");
            return false;
        }

        String planId = "PLAN-" + UUID.randomUUID().toString().substring(0, 5).toUpperCase();
        TravelPlan plan = new TravelPlan(planId, userId, destinationId, destinationName, startDate, endDate, travelers, budget, notes);
        planList.add(plan);
        saveToFile();
        return true;
    }

    public List<TravelPlan> getUserPlans(String userId) {
        List<TravelPlan> userPlans = new ArrayList<>();
        for (TravelPlan p : planList) {
            if (p.getUserId().equalsIgnoreCase(userId)) {
                userPlans.add(p);
            }
        }
        return userPlans;
    }

    public boolean deleteTravelPlan(String planId, String userId) {
        TravelPlan target = null;
        for (TravelPlan p : planList) {
            if (p.getPlanId().equalsIgnoreCase(planId) && p.getUserId().equalsIgnoreCase(userId)) {
                target = p;
                break;
            }
        }
        if (target != null) {
            planList.remove(target);
            saveToFile();
            return true;
        }
        return false;
    }
}
