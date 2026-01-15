package com.ecole.Model;

public class Site {
    private String numSite;
    private String nomSite;
    private String lieu;
    private Integer tarif;

    public Site(String numSite, String nomSite, String lieu, Integer tarif) {
        this.numSite = numSite;
        this.nomSite = nomSite;
        this.lieu = lieu;
        this.tarif = tarif;
    }

    public String getNumSite() {
        return numSite;
    }

    public void setNumSite(String numSite) {
        this.numSite = numSite;
    }

    public String getNomSite() {
        return nomSite;
    }

    public void setNomSite(String nomSite) {
        this.nomSite = nomSite;
    }

    public String getLieu() {
        return lieu;
    }

    public void setLieu(String lieu) {
        this.lieu = lieu;
    }

    public Integer getTarif() {
        return tarif;
    }

    public void setTarif(Integer tarif) {
        this.tarif = tarif;
    }

    @Override
    public String toString() {
        return "Site{" +
                "numSite='" + numSite + '\'' +
                ", nomSite='" + nomSite + '\'' +
                ", lieu='" + lieu + '\'' +
                ", tarif=" + tarif +
                '}';
    }
}
