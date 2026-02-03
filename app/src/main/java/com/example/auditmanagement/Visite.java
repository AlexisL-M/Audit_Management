package com.example.auditmanagement;

import java.io.Serializable;

public class Visite implements Serializable {
    private String nom;
    private String ville;
    private String siteId;
    private String date;

    // 1. Pour savoir si on l'affiche dans Main (false) ou Rapport (true)
    private boolean estTermine = false;

    // 2. Pour stocker le texte complet de la checklist (les cases cochées)
    private String resultatAudit = "";

    public Visite(String nom, String ville, String siteId, String date) {
        this.nom = nom;
        this.ville = ville;
        this.siteId = siteId;
        this.date = date;
        this.estTermine = false;
    }


    public String getNom() { return nom; }
    public String getVille() { return ville; }
    public String getSiteId() { return siteId; }
    public String getDate() { return date; }
    public String getNomComplet() { return "Site: " + nom + " - " + ville; }

    public boolean isEstTermine() { return estTermine; }
    public void setEstTermine(boolean estTermine) { this.estTermine = estTermine; }

    public String getResultatAudit() { return resultatAudit; }
    public void setResultatAudit(String resultatAudit) { this.resultatAudit = resultatAudit; }
}