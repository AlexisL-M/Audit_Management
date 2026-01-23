package com.example.auditmanagement;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class CheckListActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_check_list);

        RadioGroup groupEtatLieux = findViewById(R.id.groupEtatLieux);
        EditText editCommentaire = findViewById(R.id.editCommentaire);
        Button btnValider = findViewById(R.id.btnValiderAudit);

        btnValider.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int selectedId = groupEtatLieux.getCheckedRadioButtonId();
                if (selectedId == -1) {
                    Toast.makeText(CheckListActivity.this, "Veuillez choisir un état", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(CheckListActivity.this, "Audit enregistré !", Toast.LENGTH_SHORT).show();

                    finish(); // Retour à la page précédente
                }
            }
        });
    }
}