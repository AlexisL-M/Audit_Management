package com.example.auditmanagement;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class ResumeAuditActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_resume_audit);

        // Récupération de l'objet Visite envoyé depuis la liste
        Visite visite = (Visite) getIntent().getSerializableExtra("audit_selectionne");

        if (visite == null) return; // Sécurité anti-crash

        TextView tvSite = findViewById(R.id.tvSite);
        TextView tvDate = findViewById(R.id.tvDate);
        TextView tvLieu = findViewById(R.id.tvLieu);
        TextView tvType = findViewById(R.id.tvType);

        tvSite.setText("Site : " + visite.getNom());
        tvDate.setText("Date : " + visite.getDate());
        tvLieu.setText("Lieu : " + visite.getVille());
        tvType.setText("ID Audit : " + visite.getSiteId());

        // Gestion du bouton et du résultat
        Button btnDemarrer = findViewById(R.id.btnDemarrer);
        TextView tvResultat = findViewById(R.id.tvResultatRapport);

        if (visite.isEstTermine()) {
            //Si c'est temriné alors on cache le bouton et on montre le texte
            btnDemarrer.setVisibility(View.GONE);
            tvResultat.setVisibility(View.VISIBLE);
            tvResultat.setText(visite.getResultatAudit());
        } else {
            // Si c'est à faire alors on montre le bouton
            btnDemarrer.setVisibility(View.VISIBLE);
            tvResultat.setVisibility(View.GONE);

            // Permet que le clique focntionne
            btnDemarrer.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    // On crée le pont vers la CheckList
                    Intent intent = new Intent(ResumeAuditActivity.this, CheckListActivity.class);
                    // On passe la visite dans la valise
                    intent.putExtra("audit_a_faire", visite);
                    // On démarre !
                    startActivity(intent);
                }
            });
        }
    }
}