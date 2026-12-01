package com.example.med_bilel_mabrouk_tp5_imc;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Locale;

/**
 * Second activity displaying the calculated BMI, OMS interpretation with dynamic color,
 * a back button, and an implicit dial Intent for emergency number 123.
 */
public class ResultatActivity extends AppCompatActivity {

    private TextView textIMC;
    private TextView textETAT;
    private Button btnBack;
    private Button btnCall;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_resultat);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.resultat_root), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        init();
        afficherResultat();

        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        btnCall.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent callIntent = new Intent(Intent.ACTION_DIAL);
                callIntent.setData(Uri.parse("tel:123"));
                startActivity(callIntent);
            }
        });
    }

    private void init() {
        textIMC = findViewById(R.id.textIMC);
        textETAT = findViewById(R.id.textETAT);
        btnBack = findViewById(R.id.btnBack);
        btnCall = findViewById(R.id.btnCall);
    }

    private void afficherResultat() {
        Bundle extras = getIntent().getExtras();
        if (extras == null) {
            return;
        }

        String civilite = extras.getString("civilite", "");
        String prenom = extras.getString("prenom", "");
        double imc = extras.getDouble("imc", 0.0);

        String imcFormate = String.format(Locale.US, "%.2f", imc);
        textIMC.setText(civilite + " " + prenom + " votre IMC est : " + imcFormate);

        if (imc < 18.5) {
            textETAT.setText("Maigreur");
            textETAT.setTextColor(ContextCompat.getColor(this, R.color.colorOrange));
        } else if (imc <= 25.0) {
            textETAT.setText("Normal");
            textETAT.setTextColor(ContextCompat.getColor(this, R.color.colorGreen));
        } else if (imc <= 30.0) {
            textETAT.setText("Surpoids");
            textETAT.setTextColor(ContextCompat.getColor(this, R.color.colorOrange));
        } else {
            textETAT.setText("Obésité");
            textETAT.setTextColor(ContextCompat.getColor(this, R.color.colorRed));
        }
    }
}
