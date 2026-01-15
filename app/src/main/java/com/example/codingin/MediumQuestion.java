package com.example.codingin;

public class MediumQuestion {
    private String questionText;
    private String[] options; // Pilihan yang bisa diseret
    private String correctAnswer; // Jawaban benar (string)

    public MediumQuestion(String questionText, String[] options, String correctAnswer) {
        this.questionText = questionText;
        this.options = options;
        this.correctAnswer = correctAnswer;
    }

    // Getter
    public String getQuestionText() { return questionText; }
    public String[] getOptions() { return options; }
    public String getCorrectAnswer() { return correctAnswer; }
}