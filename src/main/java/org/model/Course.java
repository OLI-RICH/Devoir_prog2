package org.model;

public class Course {
    private int id;
    private String label;
    private int credits;
    private Teacher enseignant;

    public Course(int id, String label, int credits, Teacher enseignant) {
        this.id = id;
        this.label = label;
        this.credits = credits;
        this.enseignant = enseignant;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public int getCredits() {
        return credits;
    }

    public void setCredits(int credits) {
        this.credits = credits;
    }

    public Teacher getEnseignant() {
        return enseignant;
    }

    public void setEnseignant(Teacher enseignant) {
        this.enseignant = enseignant;
    }
}