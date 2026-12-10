
package com.example.myapplication;

import android.app.Activity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

public class MainActivity extends Activity {

    private EditText etEmail;
    private EditText etPassword;
    private EditText etRepeatPassword;

    private Button btnSubmit;
    private TextView tvMessage;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        initializeViews();

        tvMessage.setText("Autor: msemeniuk21");

        btnSubmit.setOnClickListener(v -> validateForm());
    }

    private void initializeViews() {
        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        etRepeatPassword = findViewById(R.id.etRepeatPassword);

        btnSubmit = findViewById(R.id.btnSubmit);
        tvMessage = findViewById(R.id.tvMessage);
    }

    private void validateForm() {

        String email = etEmail.getText().toString().trim();
        String password = etPassword.getText().toString();
        String repeatPassword =
                etRepeatPassword.getText().toString();

        if (!email.contains("@")) {
            tvMessage.setText(
                    "Nieprawidłowy adres e-mail"
            );
        } else if (!password.equals(repeatPassword)) {
            tvMessage.setText("Hasła się różnią");
        } else {
            tvMessage.setText("Witaj " + email);
        }
    }
}
