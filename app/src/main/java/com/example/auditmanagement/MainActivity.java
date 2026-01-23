package com.example.auditmanagement;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;
import java.io.*;


public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private VisiteAdapter adapter;
    private EditText searchBar;
    private Spinner spinnerFilter;

    private List<Visite> maListeComplete = new ArrayList<>(); // La base de données
    private List<Visite> listeAffichee = new ArrayList<>();   // Ce qu'on voit à l'écran

    private int triActuel = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        initList(); //on rempli la liste démo
        recyclerView = findViewById(R.id.recyclerViewVisits);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        adapter = new VisiteAdapter(listeAffichee);
        recyclerView.setAdapter(adapter);

        setupNavigationSpinner();
        setupFilterSpinner();

        // Gestion de la barre de recherche
        searchBar = findViewById(R.id.searchBar);
        searchBar.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {}
            @Override
            public void afterTextChanged(Editable s) {
                filtrerEtTrier(s.toString()); // On lance le filtre + le tri
            }
        });

        // Gestion du bouton ajouter
        FloatingActionButton fab = findViewById(R.id.fab);
        fab.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                ajouterVisite();
            }
        });
    }
    private void saveData() {
        try {
            FileOutputStream fos = openFileOutput("visites.dat", MODE_PRIVATE);
            ObjectOutputStream oos = new ObjectOutputStream(fos);
            oos.writeObject(maListeComplete);
            oos.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    private void chargeData() {
        try {
            FileInputStream fis = openFileInput("visites.dat");
            ObjectInputStream ois = new ObjectInputStream(fis);
            maListeComplete = (ArrayList<Visite>) ois.readObject();
            ois.close();
        } catch (Exception e) {
            maListeComplete = new ArrayList<>();
            e.printStackTrace();
        }
        // Si la liste est vide au démarage, on met les données de démo
        if (maListeComplete.isEmpty()) {
            initList();
            saveData();
        }
    }

    // Méthode pour filtrer
    private void filtrerEtTrier(String texteRecherche) {

        listeAffichee.clear();

        if (texteRecherche.isEmpty()) {
            listeAffichee.addAll(maListeComplete);
        } else {
            for (Visite v : maListeComplete) {
                if (v.getSiteId().toLowerCase().contains(texteRecherche.toLowerCase())) {
                    listeAffichee.add(v);
                }
            }
        }

        // On met le tri en place
        appliquerLeTri();

        // On adapte le visuel avec les modifs ajoutées
        adapter.notifyDataSetChanged();
    }

    private void appliquerLeTri() {
        if (triActuel == 0) { // DATE
            Collections.sort(listeAffichee, new Comparator<Visite>() {
                SimpleDateFormat format = new SimpleDateFormat("dd/MM/yyyy");
                @Override
                public int compare(Visite v1, Visite v2) {
                    try {
                        return format.parse(v1.getDate()).compareTo(format.parse(v2.getDate()));
                    } catch (ParseException e) { return 0; }
                }
            });
        } else if (triActuel == 1) { // VILLE
            Collections.sort(listeAffichee, new Comparator<Visite>() {
                @Override
                public int compare(Visite v1, Visite v2) {
                    return v1.getVille().compareTo(v2.getVille());
                }
            });
        } else if (triActuel == 2) { // ID
            Collections.sort(listeAffichee, new Comparator<Visite>() {
                @Override
                public int compare(Visite v1, Visite v2) {
                    return v1.getSiteId().compareTo(v2.getSiteId());
                }
            });
        }
    }

    private void ajouterVisite() {
        // Génération aléatoire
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

        maListeComplete.add(new Visite(nomSite, ville, id, date));

        String texteActuel = searchBar.getText().toString();
        filtrerEtTrier(texteActuel);
    }

    private void initList() {
        maListeComplete.add(new Visite("Server Room A", "Paris", "001", "15/01/2024"));
        maListeComplete.add(new Visite("Data Center B", "Lyon", "002", "14/01/2024"));
        maListeComplete.add(new Visite("Office Hub C", "Marseille", "003", "12/01/2024"));

        // Au début la liste affiché est une copie complète
        listeAffichee.addAll(maListeComplete);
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
                // On met à jour la variable
                triActuel = position;
                // On relance le processus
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
    }
}