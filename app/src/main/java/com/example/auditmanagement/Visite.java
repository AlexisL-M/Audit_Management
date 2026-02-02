package com.example.auditmanagement;

import java.io.Serializable;

public class Visite implements Serializable {
    private String nom;
    private String ville;
    private String siteId;
    private String date;

    public Visite(String nom, String ville, String siteId, String date) {
        this.nom = nom;
        this.ville = ville;
        this.siteId = siteId;
        this.date = date;
    }

    // Getters
    public String getNom() { return nom; }
    public String getVille() { return ville; }
    public String getSiteId() { return siteId; }
    public String getDate() { return date; }
    public String getNomComplet() { return "Site: " + nom + " - " + ville; }

}