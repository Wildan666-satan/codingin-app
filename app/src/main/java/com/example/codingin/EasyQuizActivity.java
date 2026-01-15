package com.example.codingin;

import android.os.Bundle;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class EasyQuizActivity extends AppCompatActivity {

    private List<Question> questions;
    private int currentQuestionIndex = 0;
    private int score = 0;

    // 🔹 Tambahkan list untuk menyimpan jawaban pengguna
    private List<String> userAnswers = new ArrayList<>();

    private TextView tvQuestion;
    private RadioGroup rgOptions;
    private RadioButton rbOption1, rbOption2, rbOption3, rbOption4;
    private Button btnNext;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_easy_quiz);

        // Inisialisasi soal
        questions = Arrays.asList(
                new Question(
                        "Apa kata kunci yang digunakan untuk mendeklarasikan sebuah kelas di Java?",
                        new String[]{"function", "class", "struct", "object"},
                        1
                ),
                new Question(
                        "Manakah yang merupakan tipe data primitif untuk menyimpan angka bulat di Java?",
                        new String[]{"String", "boolean", "int", "double"},
                        2
                ),
                new Question(
                        "Apa output dari: System.out.println(\"5\" + 2);",
                        new String[]{"7", "52", "Error", "5 2"},
                        1
                ),
                new Question(
                        "Manakah sintaks yang benar untuk mencetak teks ke konsol di Java?",
                        new String[]{"print(\"Halo\");", "Console.log(\"Halo\");", "System.out.print(\"Halo\");", "echo \"Halo\";"},
                        2
                ),
                new Question(
                        "Apa yang harus ada di setiap program Java agar bisa dijalankan?",
                        new String[]{"Method main", "Class bernama Program", "File bernama index.java", "Package java.util"},
                        0
                )
        );

        tvQuestion = findViewById(R.id.tvQuestion);
        rgOptions = findViewById(R.id.rgOptions);
        rbOption1 = findViewById(R.id.rbOption1);
        rbOption2 = findViewById(R.id.rbOption2);
        rbOption3 = findViewById(R.id.rbOption3);
        rbOption4 = findViewById(R.id.rbOption4);
        btnNext = findViewById(R.id.btnNext);

        loadQuestion();

        btnNext.setOnClickListener(v -> {
            int selectedId = rgOptions.getCheckedRadioButtonId();
            if (selectedId == -1) {
                Toast.makeText(this, "Pilih jawaban terlebih dahulu!", Toast.LENGTH_SHORT).show();
                return;
            }

            RadioButton selected = findViewById(selectedId);
            String selectedText = selected.getText().toString();
            int selectedOptionIndex = Integer.parseInt(selected.getTag().toString());

            // 🔹 Simpan jawaban pengguna
            userAnswers.add(selectedText);

            // Cek jawaban
            if (selectedOptionIndex == questions.get(currentQuestionIndex).getCorrectAnswerIndex()) {
                score++;
            }

            currentQuestionIndex++;

            if (currentQuestionIndex < questions.size()) {
                loadQuestion();
            } else {
                // 🔸 KUIS SELESAI → SIMPAN RIWAYAT
                Toast.makeText(this, "Kuis selesai! Skor kamu: " + score + "/" + questions.size(), Toast.LENGTH_LONG).show();

                QuizHistory history = new QuizHistory("Easy");
                for (int i = 0; i < questions.size(); i++) {
                    Question q = questions.get(i);
                    String userAns = userAnswers.get(i);
                    String correctAns = q.getOptions()[q.getCorrectAnswerIndex()];
                    boolean isCorrect = userAns.equals(correctAns);
                    history.addQuestion(q.getQuestionText(), userAns, correctAns, isCorrect);
                }
                HistoryManager.saveHistory(this, history);
                // 🔹 Simpan skor ke Dashboard
                ScoreManager scoreManager = new ScoreManager(this);
                scoreManager.saveScore("Easy", score, questions.size());

                finish();
            }
        });
    }

    private void loadQuestion() {
        Question current = questions.get(currentQuestionIndex);
        tvQuestion.setText(current.getQuestionText());

        String[] options = current.getOptions();
        rbOption1.setText(options[0]);
        rbOption2.setText(options[1]);
        rbOption3.setText(options[2]);
        rbOption4.setText(options[3]);

        rbOption1.setTag(0);
        rbOption2.setTag(1);
        rbOption3.setTag(2);
        rbOption4.setTag(3);

        rgOptions.clearCheck();
    }
}