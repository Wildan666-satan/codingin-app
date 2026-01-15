package com.example.codingin;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import com.bumptech.glide.Glide;

public class DashboardActivity extends AppCompatActivity {
    private SharedPreferences sp;

    private TextView tvWelcome;
    private CardView cardProfile, cardKelas, cardRiwayat, cardSkor;
    private Button btnExit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        ImageView ivBackground = findViewById(R.id.ivBackground);
        String urlBackground = "https://images.pexels.com/photos/270366/pexels-photo-270366.jpeg";
        Glide.with(this)
                .load(urlBackground)
                .centerCrop()
                .into(ivBackground);

        // Inisialisasi view
        tvWelcome = findViewById(R.id.tvWelcome);
        cardProfile = findViewById(R.id.cardProfile);
        cardKelas = findViewById(R.id.cardKelas);
        cardRiwayat = findViewById(R.id.cardRiwayat);
        cardSkor = findViewById(R.id.cardSkor);
        btnExit = findViewById(R.id.btnExit);

        // Ambil data dari SharedPreferences
        sp = getSharedPreferences("user", MODE_PRIVATE);
        String nama = sp.getString("nama", "Pengguna");
        int skor = sp.getInt("total_skor", 0);

        tvWelcome.setText("Halo, " + nama + "!");

        // Tampilkan skor
        TextView tvSkorText = cardSkor.findViewById(R.id.tvSkorText);
        if (tvSkorText != null) {
            tvSkorText.setText("Skor Belajar: " + skor);
        }

        // Setup klik
        cardProfile.setOnClickListener(v -> startActivity(new Intent(this, ProfileActivity.class)));
        cardKelas.setOnClickListener(v -> startActivity(new Intent(this, KelasActivity.class)));
        cardRiwayat.setOnClickListener(v -> startActivity(new Intent(this, RiwayatActivity.class)));
        cardSkor.setOnClickListener(v -> {
            Toast.makeText(this, "Skor: " + skor, Toast.LENGTH_SHORT).show();
        });

        btnExit.setOnClickListener(v -> {
            new AlertDialog.Builder(this)
                    .setTitle("Keluar")
                    .setMessage("Apakah kamu yakin ingin keluar?")
                    .setPositiveButton("Ya", (dialog, which) -> finishAffinity())
                    .setNegativeButton("Tidak", null)
                    .show();
        });
    }
}