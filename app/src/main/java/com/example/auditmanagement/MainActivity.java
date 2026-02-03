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
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.io.*;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private VisiteAdapter adapter;
    private EditText searchBar;
    private Spinner spinnerFilter;


    private List<Visite> maListeComplete = new ArrayList<>();
    private List<Visite> listeAffichee = new ArrayList<>();

    private int triActuel = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Chargement des donner par défaut
        chargeData();

        // Initialiser l'affichage
        listeAffichee.clear();
        listeAffichee.addAll(maListeComplete);

        recyclerView = findViewById(R.id.recyclerViewVisits);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        adapter = new VisiteAdapter(listeAffichee);
        recyclerView.setAdapter(adapter);

        // Configuration des menus navigation et du filtre
        setupNavigationSpinner();
        setupFilterSpinner();

        // Barre de recherche
        searchBar = findViewById(R.id.searchBar);
        searchBar.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {}
            @Override
            public void afterTextChanged(Editable s) {
                filtrerEtTrier(s.toString());
            }
        });

        // Bouton Ajouter
        FloatingActionButton fab = findViewById(R.id.fab);
        fab.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                ajouterVisite();
            }
        });
    }


    private void setupNavigationSpinner() {
        Spinner spinnerNav = findViewById(R.id.spinnerNav);
        String[] pages = {"Mes Visites", "Mes Rapports"};
        ArrayAdapter<String> adapterNav = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, pages);
        adapterNav.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerNav.setAdapter(adapterNav);

        //On vas sur la page viste par défaut donc index 0
        spinnerNav.setSelection(0);

        spinnerNav.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            boolean isFirstSelection = true;
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                if (isFirstSelection) { isFirstSelection = false; return; }

                // Si on sélectionne "Mes Rapports" donc index 1
                if (position == 1) {
                    Intent intent = new Intent(MainActivity.this, RapportActivity.class);
                    startActivity(intent);
                }
            }
            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });
    }



    private void saveData() {
        try {
            FileOutputStream fos = openFileOutput("visites.dat", MODE_PRIVATE);
            ObjectOutputStream oos = new ObjectOutputStream(fos);
            oos.writeObject(maListeComplete);
            oos.close();
        } catch (IOException e) { e.printStackTrace(); }
    }

    private void chargeData() {
        try {
            FileInputStream fis = openFileInput("visites.dat");
            ObjectInputStream ois = new ObjectInputStream(fis);
            maListeComplete = (ArrayList<Visite>) ois.readObject();
            ois.close();
        } catch (Exception e) { maListeComplete = new ArrayList<>(); }
        if (maListeComplete.isEmpty()) { initList(); saveData(); }
    }

    private void filtrerEtTrier(String texteRecherche) {
        listeAffichee.clear();

        for (Visite v : maListeComplete) {
            // Condition si le texte correspond à la recherche
            boolean correspondRecherche = v.getSiteId().toLowerCase().contains(texteRecherche.toLowerCase());

            // Condition si l'audit n'est pas terminé
            boolean pasTermine = !v.isEstTermine(); // Le point d'exclamation veut dire "inverse"

            if (correspondRecherche && pasTermine) {
                listeAffichee.add(v);
            }
        }

        appliquerLeTri();
        adapter.notifyDataSetChanged();
    }

    private void appliquerLeTri() {
        Comparator<Visite> comparator = null;
        if (triActuel == 0) { // Date
            comparator = new Comparator<Visite>() {
                SimpleDateFormat format = new SimpleDateFormat("dd/MM/yyyy");
                @Override
                public int compare(Visite v1, Visite v2) {
                    try { return format.parse(v1.getDate()).compareTo(format.parse(v2.getDate())); }
                    catch (ParseException e) { return 0; }
                }
            };
        } else if (triActuel == 1) { // Ville
            comparator = new Comparator<Visite>() {
                @Override
                public int compare(Visite v1, Visite v2) { return v1.getVille().compareTo(v2.getVille()); }
            };
        } else if (triActuel == 2) { // ID
            comparator = new Comparator<Visite>() {
                @Override
                public int compare(Visite v1, Visite v2) { return v1.getSiteId().compareTo(v2.getSiteId()); }
            };
        }
        if (comparator != null) Collections.sort(listeAffichee, comparator);
    }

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
                filtrerEtTrier(searchBar.getText().toString());
            }
            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });
    }

    private void ajouterVisite() {
        String[] villes = {"Paris", "Lyon", "Marseille", "Bordeaux", "Lille", "Nantes"};
        String[] types = {"Server Room", "Data Center", "Office Hub", "Warehouse", "Bunker"};
        String alphabet = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        String ville = villes[(int)(Math.random()*villes.length)];
        String type = types[(int)(Math.random()*types.length)];
        String id = (int)(Math.random()*900 + 100) +"";
        int day = (int)(Math.random()*28 + 1);
        int month = (int)(Math.random()*12 + 1);
        int year = (int)(Math.random()*3 + 2024);
        String date = day + "/" + month + "/" + year;
        String nomSite = type + " " + alphabet.charAt((int)(Math.random()*alphabet.length()));

        maListeComplete.add(new Visite(nomSite, ville, id, date));
        saveData();
        filtrerEtTrier(searchBar.getText().toString());
    }

    private void initList() {
        maListeComplete.add(new Visite("Server Room A", "Paris", "001", "15/01/2024"));
        maListeComplete.add(new Visite("Data Center B", "Lyon", "002", "14/01/2024"));
        maListeComplete.add(new Visite("Office Hub C", "Marseille", "003", "12/01/2024"));
    }


}