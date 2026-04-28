package com.example.hizlisepet.activities;

import android.content.Intent;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.example.hizlisepet.R;
import com.example.hizlisepet.helpers.PreferenceManager;

public class LoginActivity extends AppCompatActivity {

    private EditText edtUsername, edtPassword;
    private Button btnLogin;
    private TextView txtSignupRedirect;
    private PreferenceManager preferenceManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        initHelpers();
        initViews();
        initListeners();
        setupSignupRedirect();
    }

    private void initHelpers() {
        preferenceManager = new PreferenceManager(this);
    }

    private void initViews() {
        edtUsername = findViewById(R.id.edtUsername);
        edtPassword = findViewById(R.id.edtPassword);
        btnLogin = findViewById(R.id.btnLogin);
        txtSignupRedirect = findViewById(R.id.txtSignupRedirect);
    }

    private void initListeners() {
        btnLogin.setOnClickListener(v -> handleLogin());
    }

    private void handleLogin() {
        String inputUser = edtUsername.getText().toString().trim();
        String inputPass = edtPassword.getText().toString().trim();

        if (inputUser.isEmpty() || inputPass.isEmpty()) {
            showToast(getString(R.string.error_empty_fields));
            return;
        }

        String savedUser = preferenceManager.getUsername();
        String savedPass = preferenceManager.getPassword();

        if (inputUser.equals(savedUser) && inputPass.equals(savedPass)) {
            navigateToDashboard();
        } else {
            showToast(getString(R.string.error_invalid_credentials));
        }
    }

    private void setupSignupRedirect() {
        String text = getString(R.string.signup_redirection);
        SpannableString ss = new SpannableString(text);

        ClickableSpan clickableSpan = new ClickableSpan() {
            @Override
            public void onClick(@NonNull View view) {
                Intent intent = new Intent(LoginActivity.this, RegisterActivity.class);
                startActivity(intent);
            }
        };

        ss.setSpan(clickableSpan, 18, 28, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);

        txtSignupRedirect.setText(ss);
        txtSignupRedirect.setMovementMethod(LinkMovementMethod.getInstance());
    }

    private void navigateToDashboard() {
        Intent intent = new Intent(LoginActivity.this, DashboardActivity.class);
        startActivity(intent);
        finish();
    }

    private void showToast(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }
}