package com.example.auditmanagement;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class DetailAuditActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_resume_audit);

        //  On récupère les TextViews du XML)
        TextView tvSite = findViewById(R.id.tvSite);
        TextView tvDate = findViewById(R.id.tvDate);
        TextView tvLieu = findViewById(R.id.tvLieu);
        TextView tvType = findViewById(R.id.tvType);

        //  On récupère l'objet envoyé depuis la liste
        Visite visite = (Visite) getIntent().getSerializableExtra("audit_selectionne");

        if (visite != null) {
            // On récupère les infos de l'objet visite pour les afficher après
            tvSite.setText("Site : " + visite.getNomComplet());
            tvDate.setText("Date : " + visite.getDate());
            tvLieu.setText("Lieu : " + visite.getVille());
            tvType.setText("ID Audit : " + visite.getSiteId());
        }
    }
}