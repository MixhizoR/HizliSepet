package com.example.hizlisepet.activities;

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

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.hizlisepet.R;
import com.example.hizlisepet.helpers.PreferenceManager;

public class RegisterActivity extends AppCompatActivity {

    private EditText edtUsername, edtPassword, edtPasswordConfirm;
    private Button btnSignup;
    private TextView txtLoginRedirect;
    private PreferenceManager preferenceManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_register);

        setupWindowInsets();
        initViews();
        initHelpers();
        initListeners();
        setupLoginRedirect();
    }

    private void initViews() {
        edtUsername = findViewById(R.id.edtUsername);
        edtPassword = findViewById(R.id.edtPassword);
        edtPasswordConfirm = findViewById(R.id.edtPasswordConfirm);
        btnSignup = findViewById(R.id.btnSignup);
        txtLoginRedirect = findViewById(R.id.txtLoginRedirect);
    }

    private void initHelpers() {
        preferenceManager = new PreferenceManager(this);
    }

    private void initListeners() {
        btnSignup.setOnClickListener(v -> handleRegister());
    }

    private void handleRegister() {
        String user = edtUsername.getText().toString().trim();
        String pass = edtPassword.getText().toString().trim();
        String passConf = edtPasswordConfirm.getText().toString().trim();

        if (user.isEmpty() || pass.isEmpty() || passConf.isEmpty()) {
            showToast(getString(R.string.error_empty_fields));
            return;
        }

        if (!pass.equals(passConf)) {
            showToast(getString(R.string.error_password_mismatch));
            return;
        }

        try {
            preferenceManager.saveUser(user, pass);
            showToast(getString(R.string.success_register));
            finish();
        } catch (Exception e) {
            showToast(e.getMessage());
        }
    }

    private void setupLoginRedirect() {
        String text = getString(R.string.login_redirection);
        SpannableString ss = new SpannableString(text);

        ClickableSpan clickableSpan = new ClickableSpan() {
            @Override
            public void onClick(@NonNull View view) {
                finish();
            }
        };
        ss.setSpan(clickableSpan, 18, 29, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
        txtLoginRedirect.setText(ss);
        txtLoginRedirect.setMovementMethod(LinkMovementMethod.getInstance());
    }

    private void setupWindowInsets() {
        View mainView = findViewById(R.id.main);
        if (mainView != null) {
            ViewCompat.setOnApplyWindowInsetsListener(mainView, (v, insets) -> {
                Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
                v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
                return insets;
            });
        }
    }

    private void showToast(String message) {
        if (message != null) {
            Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
        }
    }
}