package com.example.wargalapor;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

    private EditText etNama;
    private Button btnLogin;
    private SessionManager session;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        session = new SessionManager(this);

        // Jika sudah login → langsung ke dashboard
        if (session.isLoggedIn()) {
            goToDashboard();
            return;
        }

        setContentView(R.layout.activity_login);

        etNama   = findViewById(R.id.etNama);
        btnLogin = findViewById(R.id.btnLogin);

        btnLogin.setOnClickListener(v -> {
            String nama = etNama.getText().toString().trim();

            if (TextUtils.isEmpty(nama)) {
                // ✅ Kalau kosong → tampilkan pesan, BERHENTI di sini
                Toast.makeText(this, "Nama harus diisi",
                        Toast.LENGTH_SHORT).show();
                return; // ← ini yang penting!
            }

            // ✅ Kalau ada isinya → simpan & masuk dashboard
            session.createSession(nama);
            goToDashboard();
        });
    }

    private void goToDashboard() {
        startActivity(new Intent(this, MainActivity.class));
        finish();
    }
}