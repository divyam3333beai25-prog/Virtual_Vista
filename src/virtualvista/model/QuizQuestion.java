package virtualvista.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Concrete class representing a multiple-choice question in the cultural tourism quiz.
 * Demonstrates: Array / Collections manipulation and input checking.
 */
public class QuizQuestion {
    private String questionId;
    private String questionText;
    private List<String> options;
    private int correctOptionIndex; // 0-based index (0, 1, 2, 3)
    private String explanation;

    public QuizQuestion() {
        this.options = new ArrayList<>();
    }

    public QuizQuestion(String questionId, String questionText, List<String> options,
                        int correctOptionIndex, String explanation) {
        this.questionId = questionId;
        this.questionText = questionText;
        this.options = options;
        this.correctOptionIndex = correctOptionIndex;
        this.explanation = explanation;
    }

    public String getQuestionId() {
        return questionId;
    }

    public void setQuestionId(String questionId) {
        this.questionId = questionId;
    }

    public String getQuestionText() {
        return questionText;
    }

    public void setQuestionText(String questionText) {
        this.questionText = questionText;
    }

    public List<String> getOptions() {
        return options;
    }

    public void setOptions(List<String> options) {
        this.options = options;
    }

    public int getCorrectOptionIndex() {
        return correctOptionIndex;
    }

    public void setCorrectOptionIndex(int correctOptionIndex) {
        this.correctOptionIndex = correctOptionIndex;
    }

    public String getExplanation() {
        return explanation;
    }

    public void setExplanation(String explanation) {
        this.explanation = explanation;
    }

    public boolean isCorrect(int selectedIndex) {
        return this.correctOptionIndex == selectedIndex;
    }

    @Override
    public String toString() {
        return "Question: " + questionText;
    }
}
