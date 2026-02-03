package com.example.auditmanagement;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.io.FileInputStream;
import java.io.ObjectInputStream;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

public class RapportActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private VisiteAdapter adapter;
    private EditText searchBar;
    private Spinner spinnerFilter;
    private List<Visite> maListeComplete = new ArrayList<>();
    private List<Visite> listeRapportsTermines = new ArrayList<>();
    private int triActuel = 0; // 0=date, 1=ville, 2=id

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_rapport);

        chargeData();

        // affichage
        recyclerView = findViewById(R.id.recyclerViewVisits);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        adapter = new VisiteAdapter(listeRapportsTermines);
        recyclerView.setAdapter(adapter);

        // gestion de la barre de recherche
        searchBar = findViewById(R.id.searchBar);
        searchBar.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {}
            @Override
            public void afterTextChanged(Editable s) {
                // chaque lettre tapée, on relance le filtre
                filtrerEtTrier(s.toString());
            }
        });

        // configuration des menus
        setupFilterSpinner();     // le filtre (Date, Ville...)
        setupNavigationSpinner(); // pour changer de page

        // Premier affichage (sans texte de recherche)
        filtrerEtTrier("");
    }


    private void filtrerEtTrier(String texteRecherche) {
        listeRapportsTermines.clear();

        for (Visite v : maListeComplete) {
            //Si l'audit doit être terminé (C'est la règle de cette page)
            boolean estFini = v.isEstTermine();

            // Si le texte recherché correspond (ID ou Nom)
            boolean correspondRecherche = v.getSiteId().toLowerCase().contains(texteRecherche.toLowerCase())
                    || v.getNom().toLowerCase().contains(texteRecherche.toLowerCase());

            // On ajoute seulement si les DEUX conditions sont vraies
            if (estFini && correspondRecherche) {
                listeRapportsTermines.add(v);
            }
        }

        // Une fois la liste filtrée, on la trie
        appliquerLeTri();

        // On dit à l'écran de se rafraichir
        adapter.notifyDataSetChanged();
    }

    private void appliquerLeTri() {
        if (triActuel == 0) { // date
            Collections.sort(listeRapportsTermines, new Comparator<Visite>() {
                SimpleDateFormat format = new SimpleDateFormat("dd/MM/yyyy");
                @Override
                public int compare(Visite v1, Visite v2) {
                    try { return format.parse(v1.getDate()).compareTo(format.parse(v2.getDate())); }
                    catch (ParseException e) { return 0; }
                }
            });
        } else if (triActuel == 1) { // ville
            Collections.sort(listeRapportsTermines, new Comparator<Visite>() {
                @Override
                public int compare(Visite v1, Visite v2) {
                    return v1.getVille().compareTo(v2.getVille());
                }
            });
        } else if (triActuel == 2) { // id
            Collections.sort(listeRapportsTermines, new Comparator<Visite>() {
                @Override
                public int compare(Visite v1, Visite v2) {
                    return v1.getSiteId().compareTo(v2.getSiteId());
                }
            });
        }
    }

    // configuration des spinner

    private void setupFilterSpinner() {
        spinnerFilter = findViewById(R.id.spinnerFilter);
        String[] options = {"Trier par Date", "Trier par Ville", "Trier par ID"};
        ArrayAdapter<String> adapterFilter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, options);
        adapterFilter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerFilter.setAdapter(adapterFilter);

        spinnerFilter.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                triActuel = position;
                // On réapplique le filtre actuel donc texte avec le nouveau tri
                filtrerEtTrier(searchBar.getText().toString());
            }
            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });
    }

    private void setupNavigationSpinner() {
        Spinner spinnerNav = findViewById(R.id.spinnerNav);
        String[] pages = {"Mes Visites", "Mes Rapports"};
        ArrayAdapter<String> adapterNav = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, pages);
        adapterNav.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerNav.setAdapter(adapterNav);

        spinnerNav.setSelection(1); // on met l'index 1 donc la page rapport

        spinnerNav.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            boolean isFirstSelection = true;
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                if (isFirstSelection) { isFirstSelection = false; return; }
                if (position == 0) {
                    Intent intent = new Intent(RapportActivity.this, MainActivity.class);
                    intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
                    startActivity(intent);
                    finish();
                    overridePendingTransition(0, 0);
                }
            }
            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });
    }

    // chargement des données
    private void chargeData() {
        try {
            FileInputStream fis = openFileInput("visites.dat");
            ObjectInputStream ois = new ObjectInputStream(fis);
            maListeComplete = (ArrayList<Visite>) ois.readObject();
            ois.close();
        } catch (Exception e) {
            maListeComplete = new ArrayList<>();
        }
    }
}