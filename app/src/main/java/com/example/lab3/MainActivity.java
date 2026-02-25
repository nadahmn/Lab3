package com.example.lab3;

import android.content.Intent;
import android.os.Bundle;
import android.util.Patterns;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText etNomPrenom;
    private EditText etEmail;
    private EditText etTelephone;
    private EditText etAdresse;
    private EditText etVille;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etNomPrenom = findViewById(R.id.etNomPrenom);
        etEmail = findViewById(R.id.etEmail);
        etTelephone = findViewById(R.id.etTelephone);
        etAdresse = findViewById(R.id.etAdresse);
        etVille = findViewById(R.id.etVille);

        Button btnEnvoyer = findViewById(R.id.btnEnvoyer);
        btnEnvoyer.setOnClickListener(v -> onEnvoyerClicked());
    }

    private void onEnvoyerClicked() {
        clearErrors();

        String nomPrenom = etNomPrenom.getText().toString().trim();
        String email = etEmail.getText().toString().trim();
        String telephone = etTelephone.getText().toString().trim();
        String adresse = etAdresse.getText().toString().trim();
        String ville = etVille.getText().toString().trim();

        boolean hasError = false;

        if (nomPrenom.isEmpty()) {
            etNomPrenom.setError("Champ obligatoire");
            hasError = true;
        }

        if (email.isEmpty()) {
            etEmail.setError("Champ obligatoire");
            hasError = true;
        } else if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            etEmail.setError("Email invalide");
            hasError = true;
        }

        if (telephone.isEmpty()) {
            etTelephone.setError("Téléphone obligatoire");
            hasError = true;
        }

        if (adresse.isEmpty()) {
            etAdresse.setError("Champ obligatoire");
            hasError = true;
        }

        if (ville.isEmpty()) {
            etVille.setError("Champ obligatoire");
            hasError = true;
        }

        if (hasError) {
            Toast.makeText(this, "Merci de corriger les erreurs", Toast.LENGTH_SHORT).show();
            return;
        }

        Intent intent = new Intent(MainActivity.this, SecondActivity.class);
        intent.putExtra("nomPrenom", nomPrenom);
        intent.putExtra("email", email);
        intent.putExtra("telephone", telephone);
        intent.putExtra("adresse", adresse);
        intent.putExtra("ville", ville);
        startActivity(intent);
    }

    private void clearErrors() {
        etNomPrenom.setError(null);
        etEmail.setError(null);
        etTelephone.setError(null);
        etAdresse.setError(null);
        etVille.setError(null);
    }
}
