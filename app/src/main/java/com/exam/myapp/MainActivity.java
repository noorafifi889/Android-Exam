package com.exam.myapp;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Patterns;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.snackbar.Snackbar;

public class MainActivity extends AppCompatActivity {

    private EditText editEmail, editPassword;
    private Button btnLogin;
    private boolean backPressedOnce = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editEmail    = findViewById(R.id.editEmail);
        editPassword = findViewById(R.id.editPassword);
        btnLogin     = findViewById(R.id.btnLogin);

        btnLogin.setEnabled(false);

        // ── TextWatcher shared by both fields ──────────────────────────────
        TextWatcher watcher = new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void onTextChanged(CharSequence s, int start, int before, int count) {}
            @Override
            public void afterTextChanged(Editable s) {
                String email    = editEmail.getText().toString().trim();
                String password = editPassword.getText().toString();

                boolean emailValid    = Patterns.EMAIL_ADDRESS.matcher(email).matches();
                boolean passwordValid = password.length() >= 6;

                btnLogin.setEnabled(emailValid && passwordValid);
            }
        };

        editEmail.addTextChangedListener(watcher);
        editPassword.addTextChangedListener(watcher);

        // ── Login button ───────────────────────────────────────────────────
        btnLogin.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, ModeActivity.class);
            startActivity(intent);
        });
    }

    // ── Double-back-press to exit ──────────────────────────────────────────
    @Override
    public void onBackPressed() {
        if (backPressedOnce) {
            super.onBackPressed();   // exits the app
            return;
        }

        backPressedOnce = true;
        Snackbar.make(
                findViewById(android.R.id.content),
                "Press back again to exit",
                Snackbar.LENGTH_SHORT
        ).show();

        // Reset the flag after 2 seconds so a single extra press doesn't linger
        findViewById(android.R.id.content).postDelayed(
                () -> backPressedOnce = false, 2000
        );
    }
}
