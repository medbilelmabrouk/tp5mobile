package com.example.med_bilel_mabrouk_tp5_imc;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

/**
 * First activity collecting user's first name, weight, height, and gender,
 * computing BMI (IMC), and passing the result to ResultatActivity via an explicit Intent.
 */
public class MainActivity extends AppCompatActivity {

    private EditText etPrenom;
    private EditText etPoids;
    private EditText etTaille;
    private RadioButton rbHomme;
    private RadioButton rbFemme;
    private Button btnCalculer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        init();

        btnCalculer.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String prenom = etPrenom.getText().toString().trim();
                String poidsStr = etPoids.getText().toString().trim();
                String tailleStr = etTaille.getText().toString().trim();

                if (prenom.isEmpty() || poidsStr.isEmpty() || tailleStr.isEmpty()) {
                    Toast.makeText(MainActivity.this, "Veuillez remplir tous les champs !", Toast.LENGTH_SHORT).show();
                    return;
                }

                double poids;
                double taille;
                try {
                    poids = Double.parseDouble(poidsStr);
                    taille = Double.parseDouble(tailleStr);
                } catch (NumberFormatException e) {
                    Toast.makeText(MainActivity.this, "Valeurs numériques invalides !", Toast.LENGTH_SHORT).show();
                    return;
                }

                if (poids <= 0 || taille <= 0) {
                    Toast.makeText(MainActivity.this, "Le poids et la taille doivent être positifs !", Toast.LENGTH_SHORT).show();
                    return;
                }

                double imc = poids / (taille * taille);
                String civilite = rbHomme.isChecked() ? "Monsieur" : "Madame";

                Intent intent = new Intent(MainActivity.this, ResultatActivity.class);
                intent.putExtra("prenom", prenom);
                intent.putExtra("civilite", civilite);
                intent.putExtra("imc", imc);
                startActivity(intent);
            }
        });
    }

    private void init() {
        etPrenom = findViewById(R.id.etPrenom);
        etPoids = findViewById(R.id.etPoids);
        etTaille = findViewById(R.id.etTaille);
        rbHomme = findViewById(R.id.rbHomme);
        rbFemme = findViewById(R.id.rbFemme);
        btnCalculer = findViewById(R.id.btnCalculer);
    }
}
