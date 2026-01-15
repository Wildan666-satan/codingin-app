package com.example.codingin;

// 🔹 Import wajib untuk Activity dasar
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

// 🔹 Import untuk Edge-to-Edge (status bar & navigation bar)
import androidx.activity.EdgeToEdge;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

// 🔹 Import untuk RecyclerView
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

// 🔹 Import Java standar
import java.util.List;

// 🔹 Import class buatanmu sendiri
// (Pastikan file-file ini sudah dibuat!)
// - QuizHistory.java
// - HistoryManager.java
// - HistoryAdapter.java

public class RiwayatActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_riwayat);
        EdgeToEdge.enable(this);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        RecyclerView recyclerView = findViewById(R.id.recyclerView);
        List<QuizHistory> histories = HistoryManager.loadHistories(this);
        HistoryAdapter adapter = new HistoryAdapter(histories);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);
    }
}