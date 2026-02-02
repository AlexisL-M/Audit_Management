package com.example.auditmanagement;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import androidx.appcompat.app.AppCompatActivity;

public class RapportActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_rapport);

        // affiche de la barre de navigation
        setupNavigationSpinner();
    }

    private void setupNavigationSpinner() {
        Spinner spinnerNav = findViewById(R.id.spinnerNav);

        String[] pages = {"Mes Visites", "Mes Rapports"};

        // configure l'adaptateur pour le menu déroulant
        ArrayAdapter<String> adapterNav = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, pages);
        adapterNav.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerNav.setAdapter(adapterNav);

        // On force le spinner à afficher "Mes Rapports" dès le début
        spinnerNav.setSelection(1);

        spinnerNav.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            boolean isFirstSelection = true;

            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                // Petite astuce pour éviter que le code se lance tout seul au démarrage de la page
                if (isFirstSelection) {
                    isFirstSelection = false;
                    // Sécurité : si le spinner est mal positionné, on arrête
                    if (position == 1) return;
                }

                // Si l'utilisateur clique sur "Mes Visites" (Index 0)
                if (position == 0) {
                    // On retourne vers MainActivity
                    Intent intent = new Intent(RapportActivity.this, MainActivity.class);
                    startActivity(intent);

                    finish();
                    overridePendingTransition(0, 0); // (Optionnel) supprime l'effet de glissement
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });
    }
}