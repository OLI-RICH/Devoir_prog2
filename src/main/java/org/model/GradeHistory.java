package org.model;

import java.time.Instant;

public class GradeHistory {
    private double valeur;
    private Instant dateModification;
    private String motif;

    public GradeHistory(double valeur, Instant dateModification, String motif) {
        this.valeur = valeur;
        this.dateModification = dateModification;
        this.motif = motif;
    }

    public double getValeur() {
        return valeur;
    }

    public void setValeur(double valeur) {
        this.valeur = valeur;
    }

    public Instant getDateModification() {
        return dateModification;
    }

    public void setDateModification(Instant dateModification) {
        this.dateModification = dateModification;
    }

    public String getMotif() {
        return motif;
    }

    public void setMotif(String motif) {
        this.motif = motif;
    }
}