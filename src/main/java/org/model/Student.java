package org.model;

import java.time.LocalDate;

public class Student extends Person {
    private String groupe;
    private Tutor tuteur;

    public Student(int id, String nom, String prenom, LocalDate dateNaissance,
                   String email, String telephone, String groupe, Tutor tuteur) {
        super(id, nom, prenom, dateNaissance, email, telephone);
        this.groupe = groupe;
        this.tuteur = tuteur;
    }

    public String getGroupe() {
        return groupe;
    }

    public void setGroupe(String groupe) {
        this.groupe = groupe;
    }

    public Tutor getTuteur() {
        return tuteur;
    }

    public void setTuteur(Tutor tuteur) {
        this.tuteur = tuteur;
    }
}