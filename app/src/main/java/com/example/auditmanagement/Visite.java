package com.example.auditmanagement;

public class Visite {
    private String nom;
    private String ville;
    private String siteId;
    private String date;
    private String statut;

    // Constructeur complet (5 informations)
    public Visite(String nom, String ville, int siteId, String date) {
        this.nom = nom;
        this.ville = ville;
        this.siteId = "" + siteId + "";
        this.date = date;
        this.statut = statut;
    }

    // Les Getters
    public String getNomComplet() { return "Site: " + nom + " - " + ville; }
    public String getVille() { return ville; }
    public String getSiteId() { return siteId; }
    public String getDate() { return date; }
    public String getStatut() { return statut; }
}