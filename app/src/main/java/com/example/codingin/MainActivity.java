package com.example.codingin;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText etEmail, etPassword;
    private Button btnLogin;
    private ImageView ivLoading;
    private Animation rotateAnimation;

    // Di MainActivity.java
    String url = "http://192.168.1.16/codingin/login.php";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Cek jika sudah login → langsung ke dashboard
        // (Opsional: bisa dihapus jika tidak pakai SharedPreferences)

        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        btnLogin = findViewById(R.id.btnLogin);
        ivLoading = findViewById(R.id.ivLoading);

        rotateAnimation = AnimationUtils.loadAnimation(this, R.anim.rotate);

        btnLogin.setOnClickListener(v -> handleLogin());
    }

    private void handleLogin() {
        String email = etEmail.getText().toString().trim();
        String password = etPassword.getText().toString().trim();

        if (email.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, "Email dan password wajib diisi!", Toast.LENGTH_SHORT).show();
            return;
        }

        // Tampilkan loading
        showLoading(true);

        // Simulasi proses login (2 detik)
        new Handler().postDelayed(() -> {
            // Ganti dengan validasi sesuai kebutuhan
            if ("user@coding.com".equals(email) && "123456".equals(password)) {
                // Sukses → pindah ke dashboard
                startActivity(new Intent(MainActivity.this, DashboardActivity.class));
                finish(); // Tutup MainActivity agar tidak bisa kembali
            } else {
                // Gagal
                Toast.makeText(MainActivity.this, "Email atau password salah!", Toast.LENGTH_SHORT).show();
                showLoading(false);
            }
        }, 2000);
    }

    private void showLoading(boolean show) {
        if (show) {
            ivLoading.setVisibility(View.VISIBLE);
            ivLoading.startAnimation(rotateAnimation);
            etEmail.setEnabled(false);
            etPassword.setEnabled(false);
            btnLogin.setEnabled(false);
        } else {
            ivLoading.clearAnimation();
            ivLoading.setVisibility(View.GONE);
            etEmail.setEnabled(true);
            etPassword.setEnabled(true);
            btnLogin.setEnabled(true);
        }
    }
}