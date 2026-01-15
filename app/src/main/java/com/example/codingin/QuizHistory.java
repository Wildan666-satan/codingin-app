package com.example.codingin;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class QuizHistory implements Serializable {
    private String level; // "Easy", "Medium", "Hard"
    private long timestamp;
    private List<QuestionRecord> questions;

    public QuizHistory(String level) {
        this.level = level;
        this.timestamp = System.currentTimeMillis();
        this.questions = new ArrayList<>();
    }

    public void addQuestion(String questionText, String userAnswer, String correctAnswer, boolean isCorrect) {
        questions.add(new QuestionRecord(questionText, userAnswer, correctAnswer, isCorrect));
    }

    // Getter
    public String getLevel() { return level; }
    public long getTimestamp() { return timestamp; }
    public List<QuestionRecord> getQuestions() { return questions; }

    // Inner class untuk satu soal + jawaban
    public static class QuestionRecord implements Serializable {
        private String questionText;
        private String userAnswer;
        private String correctAnswer;
        private boolean isCorrect;

        public QuestionRecord(String questionText, String userAnswer, String correctAnswer, boolean isCorrect) {
            this.questionText = questionText;
            this.userAnswer = userAnswer;
            this.correctAnswer = correctAnswer;
            this.isCorrect = isCorrect;
        }

        // Getter
        public String getQuestionText() { return questionText; }
        public String getUserAnswer() { return userAnswer; }
        public String getCorrectAnswer() { return correctAnswer; }
        public boolean isCorrect() { return isCorrect; }
    }
}