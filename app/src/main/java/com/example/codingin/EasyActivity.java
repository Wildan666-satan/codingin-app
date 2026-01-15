package com.example.codingin;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import java.util.*;

public class EasyActivity extends AppCompatActivity {

        // ✅ Opsi 1: Jadikan sebagai field (rekomendasi jika dipakai di banyak method)
        private List<Question> easyQuestions = Arrays.asList(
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

        @Override
        protected void onCreate(Bundle savedInstanceState) {
                super.onCreate(savedInstanceState);
                setContentView(R.layout.activity_level);

                // Gunakan easyQuestions di sini, misalnya:
                // loadQuiz(easyQuestions);
        }
}