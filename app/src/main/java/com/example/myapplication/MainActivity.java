
package com.example.myapplication;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText etEmail, etPassword, etRepeatPassword;
    Button btnSubmit;
    TextView tvMessage;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Pobranie elementow z widoku
        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        etRepeatPassword = findViewById(R.id.etRepeatPassword);

        btnSubmit = findViewById(R.id.btnSubmit);
        tvMessage = findViewById(R.id.tvMessage);

        // Komunikat poczatkowy
        tvMessage.setText("msemeniuk21");

        // Obsluga przycisku
        btnSubmit.setOnClickListener(v -> {

            String email = etEmail.getText().toString().trim();
            String password = etPassword.getText().toString();
            String repeatPassword = etRepeatPassword.getText().toString();

            // Sprawdzenie adresu e-mail
            if (!email.contains("@")) {
                tvMessage.setText("Nieprawidłowy adres e-mail");
            }

            // Sprawdzenie zgodnosci hasel
            else if (!password.equals(repeatPassword)) {
                tvMessage.setText("Hasła się różnią");
            }

            // Wszystko poprawne
            else {
                tvMessage.setText("Witaj " + email);
            }
        });
    }
}
