package com.example.auditmanagement;

import android.os.Bundle;
import android.text.Editable; // Import pour TextWatcher
import android.text.TextWatcher; // Import pour TextWatcher
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText; // C'est un EditText maintenant
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private VisiteAdapter adapter;
    private List<Visite> maListe = new ArrayList<>();

    // NOUVEAU : On déclare l'EditText
    private EditText searchBar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        initList();

        // Configurer le RecyclerView
        recyclerView = findViewById(R.id.recyclerViewVisits);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        adapter = new VisiteAdapter(maListe);
        recyclerView.setAdapter(adapter);

        setupNavigationSpinner();
        setupFilterSpinner();

        // --- GESTION DE LA RECHERCHE (EditText) ---
        searchBar = findViewById(R.id.searchBar);

        // On ajoute un "Watcher" qui surveille chaque lettre tapée
        searchBar.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                // On ne fait rien avant
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                // On ne fait rien pendant
            }

            @Override
            public void afterTextChanged(Editable s) {
                // C'est ici que ça se passe : quand le texte a changé
                filterList(s.toString());
            }
        });


        // Configurer le bouton FAB
        FloatingActionButton fab = findViewById(R.id.fab);
        fab.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                ajouterVisite();
            }
        });
    }

    // --- LA MÉTHODE DE FILTRAGE ---
    private void filterList(String text) {
        List<Visite> listeFiltree = new ArrayList<>();

        // On parcourt toute la liste
        for (Visite visite : maListe) {
            // C'est ici qu'on filtre par ID (getSiteId)
            // .toLowerCase() permet de trouver même si on tape en minuscules
            if (visite.getSiteId().toLowerCase().contains(text.toLowerCase())) {
                listeFiltree.add(visite);
            }
        }

        if (listeFiltree.isEmpty()) {
            // Optionnel : un petit message si rien n'est trouvé
            // Toast.makeText(this, "Aucun ID trouvé", Toast.LENGTH_SHORT).show();
        }

        // On envoie la liste filtrée à l'adaptateur
        adapter.setFilteredList(listeFiltree);
    }

    // --- TES AUTRES MÉTHODES RESTENT INCHANGÉES ---

    private void ajouterVisite() {
        String[] villes = {"Paris", "Lyon", "Marseille", "Bordeaux", "Lille", "Nantes"};
        String[] types = {"Server Room", "Data Center", "Office Hub", "Warehouse", "Bunker"};
        String alphabet = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";

        String ville = villes[(int)(Math.random()*villes.length)];
        String type = types[(int)(Math.random()*types.length)];
        String id = (int)(Math.random()*900 + 100) +"";
        int day = (int)(Math.random()*30 + 1);
        int mouths = (int)(Math.random()*11 + 1);
        int years = (int)(Math.random()*3 + 2025);
        String date = day + "/" + mouths + "/" + years;
        String lettre = alphabet.charAt((int)(Math.random()*alphabet.length())) + "";
        String nomSite = type + " " + lettre;

        maListe.add(new Visite(nomSite, ville, id, date));

        // IMPORTANT : Quand on ajoute, on rafraichit la liste complète et on vide la recherche
        adapter.setFilteredList(maListe);
        searchBar.setText(""); // On vide la barre de recherche
    }

    private void initList() {
        maListe.add(new Visite("Server Room A", "Paris", "001", "15/01/2024"));
        maListe.add(new Visite("Data Center B", "Lyon", "002", "14/01/2024"));
        maListe.add(new Visite("Office Hub C", "Marseille", "003", "12/01/2024"));
    }

    // ... (Garde tes méthodes setupNavigationSpinner et setupFilterSpinner ici, je ne les recopie pas pour ne pas faire trop long, elles ne changent pas)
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
                if (position == 0) {
                    Collections.sort(maListe, new Comparator<Visite>() {
                        SimpleDateFormat format = new SimpleDateFormat("dd/MM/yyyy");
                        @Override
                        public int compare(Visite v1, Visite v2) {
                            try {
                                Date date1 = format.parse(v1.getDate());
                                Date date2 = format.parse(v2.getDate());
                                return date1.compareTo(date2);
                            } catch (ParseException e) { return 0; }
                        }
                    });
                } else if (position == 1) {
                    Collections.sort(maListe, new Comparator<Visite>() {
                        @Override
                        public int compare(Visite v1, Visite v2) {
                            return v1.getVille().compareTo(v2.getVille());
                        }
                    });
                } else if (position == 2) {
                    Collections.sort(maListe, new Comparator<Visite>() {
                        @Override
                        public int compare(Visite v1, Visite v2) {
                            return v1.getSiteId().compareTo(v2.getSiteId());
                        }
                    });
                }
                adapter.notifyDataSetChanged();
            }
            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });
    }
}