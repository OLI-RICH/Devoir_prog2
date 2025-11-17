package org.model;

import java.time.LocalDate;

public class Tutor extends Person {
    private String lienDescription;

    public Tutor(int id, String nom, String prenom, LocalDate dateNaissance,
                 String email, String telephone, String lienDescription) {
        super(id, nom, prenom, dateNaissance, email, telephone);
        this.lienDescription = lienDescription;
    }

    public String getLienDescription() {
        return lienDescription;
    }

    public void setLienDescription(String lienDescription) {
        this.lienDescription = lienDescription;
    }
}