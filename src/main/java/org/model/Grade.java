package org.model;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

public class Grade {
    private Student etudiant;
    private Exam examen;
    private List<GradeHistory> historique;

    public Grade(Student etudiant, Exam examen, double valeurInitiale, Instant dateInitiale, String motifInitial) {
        this.etudiant = etudiant;
        this.examen = examen;
        this.historique = new ArrayList<>();
        this.historique.add(new GradeHistory(valeurInitiale, dateInitiale, motifInitial));
    }

    public void modifierNote(double nouvelleValeur, Instant dateModification, String motif) {
        this.historique.add(new GradeHistory(nouvelleValeur, dateModification, motif));
    }

    public double getNoteAt(Instant instant) {
        GradeHistory noteValide = null;

        for (GradeHistory h : historique) {
            if (!h.getDateModification().isAfter(instant)) {
                if (noteValide == null || h.getDateModification().isAfter(noteValide.getDateModification())) {
                    noteValide = h;
                }
            }
        }

        return noteValide != null ? noteValide.getValeur() : 0.0;
    }

    public Student getEtudiant() {
        return etudiant;
    }

    public void setEtudiant(Student etudiant) {
        this.etudiant = etudiant;
    }

    public Exam getExamen() {
        return examen;
    }

    public void setExamen(Exam examen) {
        this.examen = examen;
    }

    public List<GradeHistory> getHistorique() {
        return historique;
    }

    public void setHistorique(List<GradeHistory> historique) {
        this.historique = historique;
    }
}