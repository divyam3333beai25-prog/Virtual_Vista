package virtualvista.model;

/**
 * Concrete class representing the score and result achieved by a user in the quiz.
 * Demonstrates: Score logic, percentage calculations, and performance evaluation.
 */
public class QuizResult {
    private String resultId;
    private String userId;
    private String username;
    private int score;
    private int totalQuestions;
    private String completionDate;

    public QuizResult() {
    }

    public QuizResult(String resultId, String userId, String username, int score, int totalQuestions, String completionDate) {
        this.resultId = resultId;
        this.userId = userId;
        this.username = username;
        this.score = score;
        this.totalQuestions = totalQuestions;
        this.completionDate = completionDate;
    }

    public String getResultId() {
        return resultId;
    }

    public void setResultId(String resultId) {
        this.resultId = resultId;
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

    public int getScore() {
        return score;
    }

    public void setScore(int score) {
        this.score = score;
    }

    public int getTotalQuestions() {
        return totalQuestions;
    }

    public void setTotalQuestions(int totalQuestions) {
        this.totalQuestions = totalQuestions;
    }

    public String getCompletionDate() {
        return completionDate;
    }

    public void setCompletionDate(String completionDate) {
        this.completionDate = completionDate;
    }

    public double getPercentage() {
        if (totalQuestions == 0) return 0.0;
        return ((double) score / totalQuestions) * 100.0;
    }

    public String getGrade() {
        double pct = getPercentage();
        if (pct >= 80.0) return "Expert Explorer (Gold)";
        if (pct >= 60.0) return "Savvy Traveler (Silver)";
        return "Curious Wanderer (Bronze)";
    }

    @Override
    public String toString() {
        return String.format("%s: %d/%d (%.1f%%) - %s", username, score, totalQuestions, getPercentage(), getGrade());
    }
}
