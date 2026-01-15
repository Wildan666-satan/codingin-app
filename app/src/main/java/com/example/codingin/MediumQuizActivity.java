package com.example.codingin;

import android.content.ClipData;
import android.graphics.Color;
import android.os.Bundle;
import android.view.DragEvent;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class MediumQuizActivity extends AppCompatActivity {

    private List<MediumQuestion> questions;
    private int currentQuestionIndex = 0;
    private int score = 0;

    // 🔹 Simpan jawaban pengguna
    private List<String> userAnswers = new ArrayList<>();

    private TextView tvQuestion, tvDropText;
    private FrameLayout dropZone;
    private LinearLayout dragOptionsContainer;
    private Button btnNext;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_medium_quiz);

        // Inisialisasi soal
        questions = Arrays.asList(
                new MediumQuestion(
                        "Apa output dari: int x = 5; System.out.println(x++);",
                        new String[]{"5", "6", "4", "Error"},
                        "5"
                ),
                new MediumQuestion(
                        "Apa tipe data untuk menyimpan karakter tunggal di Java?",
                        new String[]{"String", "char", "int", "boolean"},
                        "char"
                ),
                new MediumQuestion(
                        "Manakah yang benar untuk membuat array integer di Java?",
                        new String[]{"int[] arr = new int[5];", "array<int> arr(5);", "int arr[5];", "List<int> arr = new List<>();"},
                        "int[] arr = new int[5];"
                ),
                new MediumQuestion(
                        "Apa hasil dari: \"Hello\".equals(\"hello\")?",
                        new String[]{"true", "false", "null", "error"},
                        "false"
                ),
                new MediumQuestion(
                        "Apa nama method yang dipanggil saat objek dibuat?",
                        new String[]{"init", "start", "constructor", "main"},
                        "constructor"
                )
        );

        tvQuestion = findViewById(R.id.tvQuestion);
        tvDropText = findViewById(R.id.tvDropText);
        dropZone = findViewById(R.id.dropZone);
        dragOptionsContainer = findViewById(R.id.dragOptionsContainer);
        btnNext = findViewById(R.id.btnNext);

        // Setup drop zone
        dropZone.setOnDragListener(new View.OnDragListener() {
            @Override
            public boolean onDrag(View v, DragEvent event) {
                switch (event.getAction()) {
                    case DragEvent.ACTION_DROP:
                        ClipData.Item item = event.getClipData().getItemAt(0);
                        String draggedText = item.getText().toString();
                        tvDropText.setText(draggedText);
                        tvDropText.setTextColor(Color.BLACK);
                        btnNext.setEnabled(true);
                        break;
                    case DragEvent.ACTION_DRAG_ENDED:
                        v.setBackgroundColor(Color.parseColor("#e0e0e0"));
                        break;
                    case DragEvent.ACTION_DRAG_ENTERED:
                        v.setBackgroundColor(Color.parseColor("#bbdefb"));
                        break;
                    case DragEvent.ACTION_DRAG_EXITED:
                        v.setBackgroundColor(Color.parseColor("#e0e0e0"));
                        break;
                }
                return true;
            }
        });

        loadQuestion();

        btnNext.setOnClickListener(v -> {
            String userAnswer = tvDropText.getText().toString().trim();
            if (userAnswer.isEmpty()) {
                Toast.makeText(this, "Seret jawaban ke kotak terlebih dahulu!", Toast.LENGTH_SHORT).show();
                return;
            }

            // 🔹 Simpan jawaban
            userAnswers.add(userAnswer);

            // Cek jawaban
            if (userAnswer.equals(questions.get(currentQuestionIndex).getCorrectAnswer())) {
                score++;
            }

            currentQuestionIndex++;

            if (currentQuestionIndex < questions.size()) {
                loadQuestion();
            } else {
                // 🔸 KUIS SELESAI → SIMPAN RIWAYAT
                Toast.makeText(this, "Kuis selesai! Skor kamu: " + score + "/" + questions.size(), Toast.LENGTH_LONG).show();

                QuizHistory history = new QuizHistory("Medium");
                for (int i = 0; i < questions.size(); i++) {
                    MediumQuestion q = questions.get(i);
                    String userAns = userAnswers.get(i);
                    String correctAns = q.getCorrectAnswer();
                    boolean isCorrect = userAns.equals(correctAns);
                    history.addQuestion(q.getQuestionText(), userAns, correctAns, isCorrect);
                }
                HistoryManager.saveHistory(this, history);

                // 🔹 Simpan skor ke Dashboard
                ScoreManager scoreManager = new ScoreManager(this);
                scoreManager.saveScore("Medium", score, questions.size());

                finish();
            }
        });
    }

    private void loadQuestion() {
        MediumQuestion q = questions.get(currentQuestionIndex);
        tvQuestion.setText(q.getQuestionText());
        tvDropText.setText("Taruh jawaban di sini");
        tvDropText.setTextColor(Color.parseColor("#757575"));
        btnNext.setEnabled(false);

        dragOptionsContainer.removeAllViews();

        for (String option : q.getOptions()) {
            TextView optionView = new TextView(this);
            optionView.setText(option);
            optionView.setPadding(24, 16, 24, 16);
            optionView.setBackgroundResource(R.drawable.bg_drag_option);
            optionView.setTextColor(Color.BLACK);
            optionView.setTextSize(16);

            optionView.setOnLongClickListener(v -> {
                ClipData data = ClipData.newPlainText("option", option);
                View.DragShadowBuilder shadow = new View.DragShadowBuilder(v);
                v.startDragAndDrop(data, shadow, null, 0);
                return true;
            });

            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.WRAP_CONTENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
            );
            params.setMargins(8, 0, 8, 0);
            dragOptionsContainer.addView(optionView, params);
        }
    }
}