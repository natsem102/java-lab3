package ru.semenishcheva.students;

import java.util.Arrays;

public class Student {
    public static final int MIN_GRADE = 2;
    public static final int MAX_GRADE = 5;

    private final String name;
    private int[] grades;

    public Student(String name, int... grades) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Имя студента не может быть пустым");
        }
        this.name = name.trim();
        setGrades(grades);
    }

    public String getName() { return name; }

    public int[] getGrades() { return grades.clone(); }

    public void setGrades(int[] grades) {
        if (grades == null) {
            throw new IllegalArgumentException("Список оценок не задан");
        }
        for (int grade : grades) {
            check(grade);
        }
        this.grades = grades.clone();
    }

    public void addGrade(int grade) {
        check(grade);
        grades = Arrays.copyOf(grades, grades.length + 1);
        grades[grades.length - 1] = grade;
    }

    public double getAverage() {
        if (grades.length == 0) return 0;
        double sum = 0;
        for (int g : grades) sum += g;
        return sum / grades.length;
    }

    public boolean isExcellent() {
        if (grades.length == 0) return false;
        for (int g : grades) {
            if (g != 5) return false;
        }
        return true;
    }

    private static void check(int grade) {
        if (grade < MIN_GRADE || grade > MAX_GRADE) {
            throw new IllegalArgumentException(
                    "Оценка " + grade + " недопустима: можно ставить только от " + MIN_GRADE + " до " + MAX_GRADE);
        }
    }

    @Override
    public String toString() {
        return name + ": " + Arrays.toString(grades);
    }
}
