package com.example.auditmanagement;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.Spinner;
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
    private EditText searchBar;
    private Spinner spinnerFilter; // Je le déclare ici pour y accéder partout

    // IMPORTANT : Deux listes distinctes
    private List<Visite> maListeComplete = new ArrayList<>(); // La base de données
    private List<Visite> listeAffichee = new ArrayList<>();   // Ce qu'on voit à l'écran

    // On garde en mémoire le tri actuel (0=Date, 1=Ville, 2=ID)
    private int triActuel = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 1. Initialiser les données
        initList();

        // 2. Configurer le RecyclerView avec la liste AFFICHEE
        recyclerView = findViewById(R.id.recyclerViewVisits);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // On donne listeAffichee à l'adapter. Comme c'est un objet (référence),
        // si on modifie son contenu ici, l'adapter le verra !
        adapter = new VisiteAdapter(listeAffichee);
        recyclerView.setAdapter(adapter);

        setupNavigationSpinner();
        setupFilterSpinner();

        // 3. Gestion de la Recherche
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

        // 4. Gestion du bouton Ajouter
        FloatingActionButton fab = findViewById(R.id.fab);
        fab.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                ajouterVisite();
            }
        });
    }

    // --- LE COEUR DU SYSTÈME : FILTRE + TRI ---
    // Cette méthode fait tout en même temps pour éviter les bugs
    private void filtrerEtTrier(String texteRecherche) {

        // 1. On vide la liste affichée (l'écran devient blanc virtuellement)
        listeAffichee.clear();

        // 2. On remplit avec les éléments qui correspondent à la recherche
        if (texteRecherche.isEmpty()) {
            listeAffichee.addAll(maListeComplete);
        } else {
            for (Visite v : maListeComplete) {
                if (v.getSiteId().toLowerCase().contains(texteRecherche.toLowerCase())) {
                    listeAffichee.add(v);
                }
            }
        }

        // 3. MAINTENANT, on applique le tri sur cette liste filtrée !
        appliquerLeTri();

        // 4. On dit à l'adapter que le contenu de la liste a changé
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

        // 1. Ajouter à la Base de données
        maListeComplete.add(new Visite(nomSite, ville, id, date));

        // 2. Relancer le système de filtre (qui va inclure le nouveau si l'ID match)
        String texteActuel = searchBar.getText().toString();
        filtrerEtTrier(texteActuel);
    }

    private void initList() {
        maListeComplete.add(new Visite("Server Room A", "Paris", "001", "15/01/2024"));
        maListeComplete.add(new Visite("Data Center B", "Lyon", "002", "14/01/2024"));
        maListeComplete.add(new Visite("Office Hub C", "Marseille", "003", "12/01/2024"));

        // Au démarrage, la liste affichée est une copie complète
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
                // On met à jour la variable globale
                triActuel = position;
                // On relance le processus (qui va prendre en compte la recherche EN PLUS du tri)
                filtrerEtTrier(searchBar.getText().toString());
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });
    }

    // Le menu navigation (inchangé)
    private void setupNavigationSpinner() {
        Spinner spinnerNav = findViewById(R.id.spinnerNav);
        String[] pages = {"Mes Visites", "Mes Rapports"};
        ArrayAdapter<String> adapterNav = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, pages);
        adapterNav.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerNav.setAdapter(adapterNav);
    }
}