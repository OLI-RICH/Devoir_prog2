package org.service;

import org.model.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class GradeServiceTest {

    private GradeService gradeService;
    private Student student1;
    private Student student2;
    private Teacher teacher;
    private Course courseProg2;
    private Exam exam1;
    private Exam exam2;
    private Instant instant1;
    private Instant instant2;
    private Instant instant3;

    @BeforeEach
    void setUp() {
        instant1 = Instant.parse("2025-01-10T10:00:00Z");
        instant2 = Instant.parse("2025-01-15T14:00:00Z");
        instant3 = Instant.parse("2025-01-20T16:00:00Z");

        Tutor tutor = new Tutor(
                1, "Malala", "hariso",
                LocalDate.of(1980, 5, 15),
                "malala.harisoa@email.com", "0351245870", "Mère"
        );

        student1 = new Student(
                1, "Martin", "Jean",
                LocalDate.of(2002, 3, 10),
                "jean.martin@student.com", "0320412549", "Groupe A", tutor
        );

        student2 = new Student(
                2, "David", "Kingshley",
                LocalDate.of(2002, 7, 20),
                "sophie.bernard@student.com", "0370415249", "Groupe B", tutor
        );

        teacher = new Teacher(
                1, "Ramarozaka", "Tokimahery",
                LocalDate.of(1975, 8, 25),
                "tokimahery.ramarozaka@school.com", "0382514723", "back-end"
        );

        courseProg2 = new Course(1, "PROG2", 5, teacher);

        exam1 = new Exam(
                1, "Examen Partiel PROG2", courseProg2,
                LocalDateTime.of(2025, 1, 12, 9, 0), 2.0
        );

        exam2 = new Exam(
                2, "Examen Final PROG2", courseProg2,
                LocalDateTime.of(2025, 1, 18, 14, 0), 3.0
        );

        List<Grade> grades = new ArrayList<>();

        Grade grade1 = new Grade(student1, exam1, 10.0, instant1, "Note initiale");
        grade1.modifierNote(12.0, instant2, "Correction d'erreur de saisie");
        grades.add(grade1);

        Grade grade2 = new Grade(student1, exam2, 15.0, instant2, "Note initiale");
        grades.add(grade2);

        Grade grade3 = new Grade(student2, exam1, 8.0, instant1, "Note initiale");
        grades.add(grade3);

        gradeService = new GradeService(grades);
    }

    @Test
    @DisplayName("Test getExamGrade - Note initiale")
    void testGetExamGradeInitial() {
        double note = gradeService.getExamGrade(exam1, student1, instant1);
        assertEquals(10.0, note, 0.01, "La note initiale devrait être 10.0");
    }

    @Test
    @DisplayName("Test getExamGrade - Note après modification")
    void testGetExamGradeAfterModification() {
        double note = gradeService.getExamGrade(exam1, student1, instant2);
        assertEquals(12.0, note, 0.01, "La note après modification devrait être 12.0");
    }

    @Test
    @DisplayName("Test getExamGrade - Note avec instant futur")
    void testGetExamGradeFuture() {
        double note = gradeService.getExamGrade(exam1, student1, instant3);
        assertEquals(12.0, note, 0.01, "La note devrait rester 12.0 dans le futur");
    }

    @Test
    @DisplayName("Test getExamGrade - Examen inexistant")
    void testGetExamGradeNonExistent() {
        Exam examInexistant = new Exam(
                999, "Examen Inexistant", courseProg2,
                LocalDateTime.now(), 1.0
        );
        double note = gradeService.getExamGrade(examInexistant, student1, instant1);
        assertEquals(0.0, note, 0.01, "La note devrait être 0.0 pour un examen inexistant");
    }

    @Test
    @DisplayName("Test getCourseGrade - Calcul note finale avec coefficients")
    void testGetCourseGradeWithCoefficients() {
        double noteCours = gradeService.getCourseGrade(courseProg2, student1, instant2);
        assertEquals(13.8, noteCours, 0.01, "La note du cours devrait être 13.8");
    }

    @Test
    @DisplayName("Test getCourseGrade - Calcul avant tous les examens")
    void testGetCourseGradeBeforeExams() {
        double noteCours = gradeService.getCourseGrade(courseProg2, student1, instant1);
        assertEquals(10.0, noteCours, 0.01, "La note du cours devrait être 10.0");
    }

    @Test
    @DisplayName("Test getCourseGrade - Étudiant sans notes")
    void testGetCourseGradeNoGrades() {
        double noteCours = gradeService.getCourseGrade(courseProg2, student2, instant2);
        assertEquals(8.0, noteCours, 0.01, "La note du cours devrait être 8.0 (seul exam1)");
    }

    @Test
    @DisplayName("Test getCourseGrade - Cours sans examens")
    void testGetCourseGradeNoExams() {
        Course autreCoursNonExistant = new Course(999, "PROG3", 5, teacher);
        double noteCours = gradeService.getCourseGrade(autreCoursNonExistant, student1, instant2);
        assertEquals(0.0, noteCours, 0.01, "La note devrait être 0.0 pour un cours sans examens");
    }

    @Test
    @DisplayName("Test modification de note - Vérifier l'historique")
    void testGradeHistoryTracking() {
        Grade grade = gradeService.getGrades().get(0);
        assertEquals(2, grade.getHistorique().size(), "L'historique devrait contenir 2 entrées");

        GradeHistory premier = grade.getHistorique().get(0);
        assertEquals(10.0, premier.getValeur(), 0.01);
        assertEquals("Note initiale", premier.getMotif());

        GradeHistory deuxieme = grade.getHistorique().get(1);
        assertEquals(12.0, deuxieme.getValeur(), 0.01);
        assertEquals("Correction d'erreur de saisie", deuxieme.getMotif());
    }

    @Test
    @DisplayName("Test calcul complexe avec plusieurs étudiants")
    void testMultipleStudentsGrades() {
        double noteStudent1 = gradeService.getCourseGrade(courseProg2, student1, instant3);
        double noteStudent2 = gradeService.getCourseGrade(courseProg2, student2, instant3);

        assertTrue(noteStudent1 > noteStudent2,
                "La note de student1 devrait être supérieure à celle de student2");
    }
}