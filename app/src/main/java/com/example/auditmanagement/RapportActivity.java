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
        setContentView(R.layout.page_rapport); // Correspond au fichier XML renommé

        setupNavigationSpinner();
    }

    private void setupNavigationSpinner() {
        Spinner spinnerNav = findViewById(R.id.spinnerNav);
        String[] pages = {"Mes Visites", "Mes Rapports"};
        ArrayAdapter<String> adapterNav = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, pages);
        adapterNav.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerNav.setAdapter(adapterNav);

        // On force la sélection sur "Mes Rapports" (Index 1)
        spinnerNav.setSelection(1);

        spinnerNav.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            boolean isFirstSelection = true;

            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                if (isFirstSelection) {
                    isFirstSelection = false;
                    // Sécurité si le spinner n'est pas sur 1
                    if (position != 1) return;
                    return;
                }

                // Si clic sur "Mes Visites" (Index 0)
                if (position == 0) {
                    Intent intent = new Intent(RapportActivity.this, MainActivity.class);
                    startActivity(intent);
                    finish(); // On ferme la page rapport
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });
    }
}