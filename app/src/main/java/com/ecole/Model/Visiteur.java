package com.ecole.Model;

public class Visiteur {
    private String numVisiteur;
    private String nomVisiteur;
    private String adresse;

    public Visiteur(String numVisiteur, String nomVisiteur, String adresse) {
        this.numVisiteur = numVisiteur;
        this.nomVisiteur = nomVisiteur;
        this.adresse = adresse;
    }

    public String getNumVisiteur() {
        return numVisiteur;
    }

    public void setNumVisiteur(String numVisiteur) {
        this.numVisiteur = numVisiteur;
    }

    public String getNomVisiteur() {
        return nomVisiteur;
    }

    public void setNomVisiteur(String nomVisiteur) {
        this.nomVisiteur = nomVisiteur;
    }

    public String getAdresse() {
        return adresse;
    }

    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

    @Override
    public String toString() {
        return "Visiteur{" +
                "numVisiteur='" + numVisiteur + '\'' +
                ", nomVisiteur='" + nomVisiteur + '\'' +
                ", adresse='" + adresse + '\'' +
                '}';
    }
}
