package com.example.lab3;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class SecondActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        TextView tvRecap = findViewById(R.id.tvRecap);
        Button btnRetour = findViewById(R.id.btnRetour);

        String nomPrenom = getIntent().getStringExtra("nomPrenom");
        String email = getIntent().getStringExtra("email");
        String telephone = getIntent().getStringExtra("telephone");
        String adresse = getIntent().getStringExtra("adresse");
        String ville = getIntent().getStringExtra("ville");

        String recap = "Nom : " + safe(nomPrenom)
                + "\nEmail : " + safe(email)
                + "\nPhone : " + safe(telephone)
                + "\nAdresse : " + safe(adresse)
                + "\nVille : " + safe(ville);

        tvRecap.setText(recap);

        btnRetour.setOnClickListener(v -> finish());
    }

    private String safe(String s) {
        return s == null ? "" : s;
    }
}
