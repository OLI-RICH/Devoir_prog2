package org.service;

import org.model.*;
import java.time.Instant;
import java.util.List;

public class GradeService {
    private List<Grade> grades;

    public GradeService(List<Grade> grades) {
        this.grades = grades;
    }

    public double getExamGrade(Exam exam, Student student, Instant t) {
        for (Grade grade : grades) {
            if (grade.getExamen().getId() == exam.getId() &&
                    grade.getEtudiant().getId() == student.getId()) {
                return grade.getNoteAt(t);
            }
        }
        return 0.0;
    }

    public double getCourseGrade(Course course, Student student, Instant t) {
        double sommeNotePonderee = 0.0;
        double sommeCoefficients = 0.0;

        for (Grade grade : grades) {
            Exam exam = grade.getExamen();

            if (exam.getCours().getId() == course.getId() &&
                    grade.getEtudiant().getId() == student.getId()) {

                if (!grade.getHistorique().isEmpty() &&
                        !grade.getHistorique().get(0).getDateModification().isAfter(t)) {

                    double noteExamen = grade.getNoteAt(t);
                    double coefficient = exam.getCoefficient();

                    sommeNotePonderee += noteExamen * coefficient;
                    sommeCoefficients += coefficient;
                }
            }
        }

        if (sommeCoefficients == 0.0) {
            return 0.0;
        }

        return sommeNotePonderee / sommeCoefficients;
    }

    public List<Grade> getGrades() {
        return grades;
    }

    public void setGrades(List<Grade> grades) {
        this.grades = grades;
    }
}