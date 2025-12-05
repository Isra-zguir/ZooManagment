package main;

import entities.*;

import java.util.*;

public class TestStudent {
    public static void main(String[] args) {

        StudentManagement sm = new StudentManagement();

        List<Student> students = new ArrayList<>();
        students.add(new Student(3, "Lina", 21));
        students.add(new Student(1, "Adam", 19));
        students.add(new Student(2, "Sofia", 22));

        System.out.println("=== Display Students ===");
        sm.displayStudents(students, System.out::println);

        System.out.println("\n=== Display Students age > 20 ===");
        sm.displayStudentsByFilter(students, s -> s.getAge() > 20, System.out::println);

        System.out.println("\n=== Student Names ===");
        System.out.println(sm.returnStudentsNames(students, Student::getName));

        System.out.println("\n=== Sorted by ID ===");
        sm.sortStudentsById(students, Comparator.comparing(Student::getId));
        sm.displayStudents(students, System.out::println);

        System.out.println("\n=== New Student Created ===");
        Student newStudent = sm.createStudent(() -> new Student(4, "Nour", 18));
        System.out.println(newStudent);
    }
}
