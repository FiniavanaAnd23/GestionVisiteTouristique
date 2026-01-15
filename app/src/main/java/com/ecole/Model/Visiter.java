package com.ecole.Model;

import java.util.Date;

public class Visiter {
    private String idVisiter;
    private String numVisiteur;
    private String numSite;
    private Date date;
    private Integer nbJour;

    public Visiter(String idVisiter, String numVisiteur, String numSite, Date date, Integer nbJour) {
        this.idVisiter = idVisiter;
        this.numVisiteur = numVisiteur;
        this.numSite = numSite;
        this.date = date;
        this.nbJour = nbJour;
    }

    public String getIdVisiter() {
        return idVisiter;
    }

    public void setIdVisiter(String idVisiter) {
        this.idVisiter = idVisiter;
    }

    public String getNumVisiteur() {
        return numVisiteur;
    }

    public void setNumVisiteur(String numVisiteur) {
        this.numVisiteur = numVisiteur;
    }

    public String getNumSite() {
        return numSite;
    }

    public void setNumSite(String numSite) {
        this.numSite = numSite;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public Integer getNbJour() {
        return nbJour;
    }

    public void setNbJour(Integer nbJour) {
        this.nbJour = nbJour;
    }

    @Override
    public String toString() {
        return "Visiter{" +
                "idVisiter='" + idVisiter + '\'' +
                ", numVisiteur='" + numVisiteur + '\'' +
                ", numSite='" + numSite + '\'' +
                ", date=" + date +
                ", nbJour=" + nbJour +
                '}';
    }
}
