package com.example.auditmanagement;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class ResumeAuditActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_resume_audit);

        Button btnDemarrer = findViewById(R.id.btnDemarrer);

        btnDemarrer.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Ici on appelle ChecklistActivity (vérifie l'orthographe !)
                Intent intent = new Intent(ResumeAuditActivity.this, CheckListActivity.class);
                startActivity(intent);
            }
        });
    }
}