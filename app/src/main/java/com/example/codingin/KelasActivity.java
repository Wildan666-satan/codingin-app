package com.example.codingin;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class KelasActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_kelas);
        EdgeToEdge.enable(this);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // 🔗 Tambahkan ini!
        findViewById(R.id.btnEasy).setOnClickListener(v -> {
            startActivity(new Intent(KelasActivity.this, EasyQuizActivity.class));
        });

        findViewById(R.id.btnMedium).setOnClickListener(v -> {
            startActivity(new Intent(KelasActivity.this, MediumQuizActivity.class));
        });


        findViewById(R.id.btnHard).setOnClickListener(v -> {
            startActivity(new Intent(KelasActivity.this, HardQuizActivity.class));
        });
        // Opsional: tambahkan untuk Medium dan Hard nanti
        // findViewById(R.id.btnMedium).setOnClickListener(...);
        // findViewById(R.id.btnHard).setOnClickListener(...);
    }
}