
import java.util.ArrayList;
import java.io.*;
import java.nio.file.*;

public class StudentManagement {

    ArrayList<Student> students = new ArrayList<>();

    // Constructor: loads saved students when application starts
    StudentManagement() {
        loadStudents();
    }

    // Add Student
    void addStudent(Student s) {
        students.add(s);
        saveStudents();
        System.out.println("Student added successfully!");
    }

    // Display Students
    void displayStudents() {
        for (Student s : students) {
            s.displayDetails();
            System.out.println("----------------");
        }
    }

    // Search Student
    void searchStudent(int rollNumber) {
        for (Student s : students) {
            if (s.rollNumber == rollNumber) {
                s.displayDetails();
                return;
            }
        }
        System.out.println("Student not found!");
    }

    // Delete Student
    void deleteStudent(int rollNumber) {
        for (Student s : students) {
            if (s.rollNumber == rollNumber) {
                students.remove(s);
                saveStudents();
                System.out.println("Student deleted!");
                return;
            }
        }
        System.out.println("Student not found!");
    }

    // Save Students to File
    void saveStudents() {
        try (BufferedWriter writer =
             Files.newBufferedWriter(Paths.get("students.txt"))) {

            for (Student s : students) {
                writer.write(s.name + "\t" +
                             s.rollNumber + "\t" +
                             s.course);
                writer.newLine();
            }

        } catch (IOException e) {
            System.out.println("Error saving student records!");
            e.printStackTrace();
        }
    }

    // Load Students from File
    void loadStudents() {
        Path path = Paths.get("students.txt");

        if (!Files.exists(path)) {
            return;
        }

        try (BufferedReader reader =
             Files.newBufferedReader(path)) {

            String line;

            while ((line = reader.readLine()) != null) {
                String[] data = line.split("\t", -1);

                if (data.length == 3) {
                    String name = data[0];
                    int roll = Integer.parseInt(data[1]);
                    String course = data[2];

                    students.add(new Student(name, roll, course));
                }
            }

        } catch (IOException | NumberFormatException e) {
            System.out.println("Error loading student records!");
            e.printStackTrace();
        }
    }
}
