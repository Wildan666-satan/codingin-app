package com.example.codingin;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.textfield.TextInputEditText;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class HardQuizActivity extends AppCompatActivity {

    private List<HardQuestion> questions;
    private int currentQuestionIndex = 0;
    private int score = 0;

    // 🔹 Simpan jawaban pengguna
    private List<String> userAnswers = new ArrayList<>();

    private TextView tvQuestion;
    private TextInputEditText etAnswer;
    private Button btnSubmit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_hard_quiz);

        // Inisialisasi 5 soal essay
        questions = Arrays.asList(
                new HardQuestion(
                        "Jelaskan perbedaan antara '==' dan '.equals()' dalam Java!",
                        new String[]{"reference", "value", "objek", "memori", "string pool"}
                ),
                new HardQuestion(
                        "Apa itu 'garbage collection' di Java dan kapan ia dijalankan?",
                        new String[]{"memory", "heap", "unused", "otomatis", "referensi"}
                ),
                new HardQuestion(
                        "Jelaskan konsep 'inheritance' dalam pemrograman berorientasi objek!",
                        new String[]{"warisan", "parent", "child", "extends", "reuse"}
                ),
                new HardQuestion(
                        "Apa fungsi dari keyword 'static' dalam Java?",
                        new String[]{"class level", "shared", "tanpa objek", "memory", "method"}
                ),
                new HardQuestion(
                        "Jelaskan apa itu 'exception handling' dan sebutkan minimal 2 keyword yang digunakan!",
                        new String[]{"try", "catch", "finally", "error", "runtime", "handle"}
                )
        );

        tvQuestion = findViewById(R.id.tvQuestion);
        etAnswer = findViewById(R.id.etAnswer);
        btnSubmit = findViewById(R.id.btnSubmit);

        loadQuestion();

        btnSubmit.setOnClickListener(v -> {
            String userAnswer = etAnswer.getText().toString().trim();
            if (userAnswer.isEmpty()) {
                Toast.makeText(this, "Silakan isi jawaban terlebih dahulu!", Toast.LENGTH_SHORT).show();
                return;
            }

            // 🔹 Simpan jawaban
            userAnswers.add(userAnswer);

            // Cek jawaban
            if (questions.get(currentQuestionIndex).isCorrect(userAnswer)) {
                score++;
                Toast.makeText(this, "Benar! 👍", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Belum tepat. Coba lagi!", Toast.LENGTH_SHORT).show();
            }

            currentQuestionIndex++;

            if (currentQuestionIndex < questions.size()) {
                loadQuestion();
            } else {
                // 🔸 KUIS SELESAI → SIMPAN RIWAYAT
                Toast.makeText(this, "Kuis selesai!\nSkor kamu: " + score + "/" + questions.size(), Toast.LENGTH_LONG).show();

                QuizHistory history = new QuizHistory("Hard");
                for (int i = 0; i < questions.size(); i++) {
                    HardQuestion q = questions.get(i);
                    String userAns = userAnswers.get(i);
                    // Untuk essay, jawaban benar adalah kata kunci — jadi kita simpan semua kata kunci sebagai "correct answer"
                    String correctAns = String.join(", ", q.getAcceptableKeywords());
                    boolean isCorrect = q.isCorrect(userAns);
                    history.addQuestion(q.getQuestionText(), userAns, correctAns, isCorrect);
                }
                HistoryManager.saveHistory(this, history);

                // 🔹 Simpan skor ke Dashboard
                ScoreManager scoreManager = new ScoreManager(this);
                scoreManager.saveScore("Hard", score, questions.size());

                finish();
            }
        });
    }

    private void loadQuestion() {
        etAnswer.setText("");
        tvQuestion.setText(questions.get(currentQuestionIndex).getQuestionText());
    }
}