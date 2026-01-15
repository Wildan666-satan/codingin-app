package com.example.codingin;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class ProfileActivity extends AppCompatActivity {

    private EditText etNama, etEmail, etPassword;
    private Button btnSimpan, btnReset;
    private SharedPreferences sp;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        sp = getSharedPreferences("user", MODE_PRIVATE);

        // Inisialisasi view
        etNama = findViewById(R.id.etNama);
        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        btnSimpan = findViewById(R.id.btnSimpan);
        btnReset = findViewById(R.id.btnReset);

        // Muat data saat dibuka
        loadData();

        // Simpan perubahan
        btnSimpan.setOnClickListener(v -> saveData());

        // Reset password ke default
        btnReset.setOnClickListener(v -> {
            SharedPreferences.Editor editor = sp.edit();
            editor.putString("password", "123456"); // reset ke default
            editor.apply(); // ⚠️ WAJIB!

            Toast.makeText(ProfileActivity.this, "Password berhasil direset!\nPassword baru: 123456", Toast.LENGTH_LONG).show();

            // Kosongkan field password
            etPassword.setText("");
        });
    }

    private void loadData() {
        String nama = sp.getString("nama", "");
        String email = sp.getString("email", "");
        etNama.setText(nama);
        etEmail.setText(email);
        etPassword.setText(""); // jangan tampilkan password
    }

    private void saveData() {
        String nama = etNama.getText().toString().trim();
        String email = etEmail.getText().toString().trim();
        String password = etPassword.getText().toString();

        if (nama.isEmpty() || email.isEmpty()) {
            Toast.makeText(this, "Nama dan email wajib diisi!", Toast.LENGTH_SHORT).show();
            return;
        }

        SharedPreferences.Editor editor = sp.edit();
        editor.putString("nama", nama);
        editor.putString("email", email);
        if (!password.isEmpty()) {
            editor.putString("password", password);
        }
        editor.apply();

        Toast.makeText(this, "Profil berhasil diperbarui!", Toast.LENGTH_SHORT).show();

        // Kembali ke dashboard
        Intent intent = new Intent(this, DashboardActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
        startActivity(intent);
    }
}