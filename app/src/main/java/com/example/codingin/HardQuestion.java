package com.example.codingin;

public class HardQuestion {
    private String questionText;
    private String[] acceptableKeywords; // Kata kunci yang diterima

    public HardQuestion(String questionText, String[] acceptableKeywords) {
        this.questionText = questionText;
        this.acceptableKeywords = acceptableKeywords;
    }

    public String getQuestionText() { return questionText; }
    public String[] getAcceptableKeywords() { return acceptableKeywords; }

    // Cek apakah jawaban mengandung salah satu kata kunci (case-insensitive)
    public boolean isCorrect(String userAnswer) {
        if (userAnswer == null || userAnswer.trim().isEmpty()) return false;
        String lowerAnswer = userAnswer.toLowerCase();
        for (String keyword : acceptableKeywords) {
            if (lowerAnswer.contains(keyword.toLowerCase())) {
                return true;
            }
        }
        return false;
    }
}