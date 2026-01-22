package com.example.auditmanagement;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.floatingactionbutton.FloatingActionButton; // Import pour le bouton
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.*;

public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private VisiteAdapter adapter;
    private List<Visite> maListe;

    // Pour le hasard
    private Random random = new Random();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 1. Initialiser la liste
        initList();

        // 2. Configurer le RecyclerView
        recyclerView = findViewById(R.id.recyclerViewVisits);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        adapter = new VisiteAdapter(maListe);
        recyclerView.setAdapter(adapter);

        // 3. Configurer les menus
        setupNavigationSpinner();
        setupFilterSpinner();

        // 4. GESTION DU BOUTON (+)
        FloatingActionButton fab = findViewById(R.id.fab);
        fab.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                ajouterVisite();
            }
        });
    }

    private void ajouterVisite() {
        String[] villes = {"Paris", "Lyon", "Marseille", "Bordeaux", "Lille", "Nantes"};
        String[] types = {"Server Room", "Data Center", "Office Hub", "Warehouse", "Bunker"};
        String  alphabet = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";

        String ville = villes[(int)(Math.random()*villes.length)];
        String type = types[(int)(Math.random()*types.length)];

        int id = (int)(Math.random()*900 + 100);
        int day = (int)(Math.random()*30 + 1);
        int mouths = (int)(Math.random()*11 + 1);
        int years = (int)(Math.random()*2025 + 3);
        String date = day + "/" + mouths + "/" + years;

        // Le nom complet sera un mélange (ex: "Bunker C")
        String lettre = (int)Math.random().choice(alphabet);
        String nomSite = type + " " + lettre;

        Visite nouvelleVisite = new Visite(nomSite, ville, id, date);

        // --- 3. On l'ajoute à la liste ---
        maListe.add(0, nouvelleVisite); // Le "0" ajoute tout en haut de la liste !

        // --- 4. On prévient l'adaptateur pour qu'il mette à jour l'écran ---
        adapter.notifyDataSetChanged();

        // Petit message pour confirmer
        Toast.makeText(this, "Visite ajoutée : " + nomSite, Toast.LENGTH_SHORT).show();
    }

    private void initList() {
        maListe = new ArrayList<>();
        maListe.add(new Visite("Server Room A", "Paris", "001", "15/01/2024", "À faire"));
        maListe.add(new Visite("Data Center B", "Lyon", "002", "14/01/2024", "En cours"));
        maListe.add(new Visite("Office Hub C", "Marseille", "003", "12/01/2024", "Terminé"));
    }

    private void setupNavigationSpinner() {
        Spinner spinnerNav = findViewById(R.id.spinnerNav);
        String[] pages = {"Mes Visites", "Mes Rapports"};
        ArrayAdapter<String> adapterNav = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, pages);
        adapterNav.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerNav.setAdapter(adapterNav);
    }

    private void setupFilterSpinner() {
        Spinner spinnerFilter = findViewById(R.id.spinnerFilter);
        String[] options = {"Trier par Date", "Trier par Ville", "Trier par ID"};
        ArrayAdapter<String> adapterFilter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, options);
        adapterFilter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerFilter.setAdapter(adapterFilter);

        spinnerFilter.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                if(position == 1) { // Ville
                    Collections.sort(maListe, new Comparator<Visite>() {
                        public int compare(Visite v1, Visite v2) { return v1.getVille().compareTo(v2.getVille()); }
                    });
                } else if (position == 2) { // ID
                    Collections.sort(maListe, new Comparator<Visite>() {
                        public int compare(Visite v1, Visite v2) { return v1.getSiteId().compareTo(v2.getSiteId()); }
                    });
                }
                adapter.notifyDataSetChanged();
            }
            @Override public void onNothingSelected(AdapterView<?> parent) {}
        });
    }
}