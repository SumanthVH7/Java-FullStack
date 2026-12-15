/*
Practical Assignment: College Student Registration System

Requirements:

1. Create a predefined course list using List.of().
2. Store student ID and student name using Map.of().
3. Display all available courses.
4. Retrieve a student using their ID.
5. Check whether a student's name is blank using isBlank().
6. Remove unnecessary spaces using strip().
7. Print a welcome message using repeat().
8. Display multiple course names using lines().

Bonus challenges:

- Try adding a new course to the immutable list.
- Try updating a student name in the immutable map.
- Observe and explain the exceptions.

Expected outcome: Students should understand how multiple Java 9 and Java 11 APIs can be used together in one application.
*/

import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class Day_9 {

    public static void main(String[] args) {

        List<String> courses = List.of(
                "Java Programming",
                "Data Structures",
                "Database Systems",
                "Web Development",
                "Machine Learning");

        Map<Integer, String> students = Map.of(
                101, "  Aarav Sharma  ",
                102, "Priya Nair",
                103, "   ",
                104, "  Rohan Verma",
                105, "Sneha Reddy   ");

        String border = "=".repeat(50);
        System.out.println(border);
        System.out.println("   WELCOME TO COLLEGE STUDENT REGISTRATION SYSTEM");
        System.out.println(border);

        System.out.println("\nAvailable Courses:");
        for (int i = 0; i < courses.size(); i++) {
            System.out.println("  " + (i + 1) + ". " + courses.get(i));
        }

        String courseBlock = String.join("\n", courses);
        System.out.println("\nCourses printed using lines():");
        courseBlock.lines()
                .map(course -> " - " + course)
                .forEach(System.out::println);

        System.out.println("\n" + "-".repeat(50));
        System.out.println("Student Lookup:");
        System.out.println("-".repeat(50));

        for (Map.Entry<Integer, String> entry : new TreeMap<>(students).entrySet()) {
            printStudent(students, entry.getKey());
        }

        printStudent(students, 999);

        System.out.println("\n" + "=".repeat(50));
        System.out.println("BONUS: Immutable Collection Exceptions");
        System.out.println("=".repeat(50));

        try {
            courses.add("Cloud Computing");
        } catch (UnsupportedOperationException e) {
            System.out.println("\n[List.of] courses.add(...) failed!");
            System.out.println("Exception : " + e);
            System.out.println("Reason    : List.of() returns an immutable list, so add/remove/set are not allowed.");
        }

        try {
            students.put(102, "Priya N.");
        } catch (UnsupportedOperationException e) {
            System.out.println("\n[Map.of] students.put(...) failed!");
            System.out.println("Exception : " + e);
            System.out.println("Reason    : Map.of() returns an immutable map, so put/remove/clear are not allowed.");
        }

        System.out.println("\nCourses after failed add : " + courses);
        System.out.println("Student 102 after failed put: " + students.get(102));

        System.out.println("\n" + "=".repeat(50));
        System.out.println("   Registration System Finished. Thank you!");
        System.out.println("=".repeat(50));
    }

    private static void printStudent(Map<Integer, String> students, int id) {
        String rawName = students.get(id);

        if (rawName == null) {
            System.out.println("ID " + id + " -> Student not found.");
            return;
        }

        if (rawName.isBlank()) {
            System.out.println("ID " + id + " -> Invalid record: name is blank.");
            return;
        }

        String cleanName = rawName.strip();
        System.out.println("ID " + id + " -> Raw: [" + rawName + "]  Clean: [" + cleanName + "]");
    }
}