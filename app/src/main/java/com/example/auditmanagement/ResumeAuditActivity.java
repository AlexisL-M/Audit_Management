package com.example.auditmanagement;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class ResumeAuditActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_resume_audit);

        // On récupère les infos du site
        TextView tvSite = findViewById(R.id.tvSite);
        TextView tvDate = findViewById(R.id.tvDate);
        TextView tvLieu = findViewById(R.id.tvLieu);
        TextView tvType = findViewById(R.id.tvType);

        Visite visite = (Visite) getIntent().getSerializableExtra("audit_selectionne");

        if (visite != null) {
            tvSite.setText("Site : " + visite.getNom());
            tvDate.setText("Date : " + visite.getDate());
            tvLieu.setText("Lieu : " + visite.getVille());
            tvType.setText("ID Audit : " + visite.getSiteId());
        }
    }
}