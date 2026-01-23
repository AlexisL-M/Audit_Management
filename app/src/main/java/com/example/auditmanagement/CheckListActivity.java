package com.example.auditmanagement;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class CheckListActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Vérifie bien que ton fichier XML s'appelle activity_check_list ou activity_checklist
        setContentView(R.layout.activity_check_list);

        // On cherche le bouton qu'on va créer dans le XML juste après
        Button btnValider = findViewById(R.id.btnValiderAudit);

        btnValider.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Message de confirmation d'enregistrement d'audit
                Toast.makeText(CheckListActivity.this, "Audit enregistré !", Toast.LENGTH_SHORT).show();
                // Revenir à la page précédente
                finish();
            }
        });
    }
}