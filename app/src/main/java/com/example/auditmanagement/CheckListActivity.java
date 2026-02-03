package com.example.auditmanagement;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class CheckListActivity extends AppCompatActivity {

    private Visite visiteEnCours;
    private List<Visite> listeComplete;

    private RadioGroup rg1, rg2, rg3, rg4, rg5, rg6;
    private EditText et1, et2, et3, et4, et5, et6;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_check_list);

        // On récupère la visite envoyée par ResumeAuditActivity
        visiteEnCours = (Visite) getIntent().getSerializableExtra("audit_a_faire");

        initViews(); // Permet de liée les variables aux IDs du XML

        Button btnTerminer = findViewById(R.id.btnTerminer);
        btnTerminer.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                validerEtSauvegarder();
            }
        });
    }

    private void initViews() {
        // Relie tous les RadioGroups et EditTexts au XML
        rg1 = findViewById(R.id.rg1); et1 = findViewById(R.id.et1);
        rg2 = findViewById(R.id.rg2); et2 = findViewById(R.id.et2);
        rg3 = findViewById(R.id.rg3); et3 = findViewById(R.id.et3);
        rg4 = findViewById(R.id.rg4); et4 = findViewById(R.id.et4);
        rg5 = findViewById(R.id.rg5); et5 = findViewById(R.id.et5);
        rg6 = findViewById(R.id.rg6); et6 = findViewById(R.id.et6);
    }

    private void validerEtSauvegarder() {
        if (visiteEnCours == null) return;

        // Construction du texte par rapport
        StringBuilder sb = new StringBuilder();
        sb.append("RÉSULTATS DE L'AUDIT :\n\n");
        sb.append(lireLigne(1, "Sécurité", rg1, et1));
        sb.append(lireLigne(2, "Énergie", rg2, et2));
        sb.append(lireLigne(3, "Brassage", rg3, et3));
        sb.append(lireLigne(4, "Connectivité", rg4, et4));
        sb.append(lireLigne(5, "Étiquetage", rg5, et5));
        sb.append(lireLigne(6, "Ventilation", rg6, et6));

        // On met à jour l'objet Visite
        visiteEnCours.setResultatAudit(sb.toString());
        visiteEnCours.setEstTermine(true);

        // Permet de sauvegarder dans le fichier
        chargerListeFichier();

        // On remplace l'ancienne version par la nouvelle dans la liste
        boolean trouve = false;
        for (int i = 0; i < listeComplete.size(); i++) {
            if (listeComplete.get(i).getSiteId().equals(visiteEnCours.getSiteId())) {
                listeComplete.set(i, visiteEnCours);
                trouve = true;
                break;
            }
        }
        if (!trouve) listeComplete.add(visiteEnCours); // Sécurité

        sauvegarderFichier();

        // Permet de retourner à l'accueil une fois l'audit fini
        Toast.makeText(this, "Audit terminé !", Toast.LENGTH_SHORT).show();
        Intent intent = new Intent(CheckListActivity.this, MainActivity.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
        startActivity(intent);
        finish();
    }

    private String lireLigne(int num, String titre, RadioGroup rg, EditText et) {
        String statut = "Non renseigné";
        int id = rg.getCheckedRadioButtonId();
        if (id != -1) {
            RadioButton rb = findViewById(id);
            statut = rb.getText().toString();
        }
        String comm = et.getText().toString().trim();
        if (comm.isEmpty()) comm = "-";

        return num + ". " + titre + " : [" + statut + "]\n   Note : " + comm + "\n\n";
    }

    private void chargerListeFichier() {
        try {
            FileInputStream in = openFileInput("visites.dat");
            ObjectInputStream out = new ObjectInputStream(in);
            listeComplete = (ArrayList<Visite>) out.readObject();
            out.close();
        } catch (Exception e) { listeComplete = new ArrayList<>(); }
    }

    private void sauvegarderFichier() {
        try {
            FileOutputStream out = openFileOutput("visites.dat", MODE_PRIVATE);
            ObjectOutputStream outo = new ObjectOutputStream(out);
            outo.writeObject(listeComplete);
            outo.close();
        } catch (Exception e) { e.printStackTrace(); }
    }
}