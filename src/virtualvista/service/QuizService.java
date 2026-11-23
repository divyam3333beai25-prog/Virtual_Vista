package virtualvista.service;

import virtualvista.model.QuizQuestion;
import virtualvista.model.QuizResult;
import virtualvista.util.DataInitializer;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * Service class handling the tourism educational quiz engine.
 * Demonstrates: Score computation, List traversal, grade assignment.
 */
public class QuizService {
    private final List<QuizQuestion> questionBank;
    private final List<QuizResult> quizHistory;

    public QuizService() {
        this.questionBank = new ArrayList<>(DataInitializer.getDefaultQuizQuestions());
        this.quizHistory = new ArrayList<>();
    }

    public List<QuizQuestion> getQuestions() {
        return questionBank;
    }

    public QuizResult evaluateQuiz(String userId, String username, List<Integer> userAnswers) {
        int score = 0;
        int total = questionBank.size();

        for (int i = 0; i < total; i++) {
            if (i < userAnswers.size()) {
                int selected = userAnswers.get(i);
                if (questionBank.get(i).isCorrect(selected)) {
                    score++;
                }
            }
        }

        String resId = "RES-" + UUID.randomUUID().toString().substring(0, 5).toUpperCase();
        String date = LocalDate.now().toString();
        QuizResult result = new QuizResult(resId, userId, username, score, total, date);
        quizHistory.add(result);
        return result;
    }

    public List<QuizResult> getUserHistory(String userId) {
        List<QuizResult> userResults = new ArrayList<>();
        for (QuizResult r : quizHistory) {
            if (r.getUserId().equalsIgnoreCase(userId)) {
                userResults.add(r);
            }
        }
        return userResults;
    }
}
