 
import javax.swing.*;

public class StudentGUI {

    public static void main(String[] args) {

        JFrame frame = new JFrame("Student Management System");

        frame.setSize(800, 600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null);

         StudentManagement sm = new StudentManagement();

        JLabel heading = new JLabel("STUDENT MANAGEMENT SYSTEM");
        heading.setBounds(170, 30, 300, 30);
        frame.add(heading);

        JLabel nameLabel = new JLabel("Student Name:");
        nameLabel.setBounds(80, 100, 120, 30);
        frame.add(nameLabel);

        JTextField nameField = new JTextField();
        nameField.setBounds(220, 100, 200, 30);
        frame.add(nameField);

        JLabel rollLabel = new JLabel("Roll Number:");
        rollLabel.setBounds(80, 160, 120, 30);
        frame.add(rollLabel);

        JTextField rollField = new JTextField();
        rollField.setBounds(220, 160, 200, 30);
        frame.add(rollField);

        JLabel courseLabel = new JLabel("Course:");
        courseLabel.setBounds(80, 220, 120, 30);
        frame.add(courseLabel);

        JTextField courseField = new JTextField();
        courseField.setBounds(220, 220, 200, 30);
        frame.add(courseField);
        // ADD BUTTON CODE HERE

        JButton addButton = new JButton("Add Student");
        addButton.setBounds(60, 290, 120, 35);
        frame.add(addButton);

addButton.addActionListener(e -> {

    String name = nameField.getText();
    int roll = Integer.parseInt(rollField.getText());
    String course = courseField.getText();
    Student s = new Student(name, roll, course);

    sm.addStudent(s);
    sm.saveStudents();

    JOptionPane.showMessageDialog(frame, "Student Added Successfully!");

});
        JButton searchButton = new JButton("Search Student");
        searchButton.setBounds(195, 290, 130, 35);
        frame.add(searchButton);

        

searchButton.addActionListener(e -> {

    String rollText = JOptionPane.showInputDialog(
        frame, "Enter Roll Number to Search:"
    );

    if (rollText != null && !rollText.trim().isEmpty()) {

        try {
            int roll = Integer.parseInt(rollText);
            boolean found = false;

            for (Student s : sm.students) {
                if (s.rollNumber == roll) {

                    JOptionPane.showMessageDialog(frame,
                        "Student Name: " + s.name +
                        "\nRoll Number: " + s.rollNumber +
                        "\nCourse: " + s.course
                    );

                    found = true;
                    break;
                }
            }

            if (!found) {
                JOptionPane.showMessageDialog(frame, "Student Not Found!");
            }

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(frame, "Enter a valid roll number!");
        }
    }
});

        JButton deleteButton = new JButton("Delete Student");
        deleteButton.setBounds(340, 290, 130, 35);
        frame.add(deleteButton);
        
deleteButton.addActionListener(e -> {

    String rollText = JOptionPane.showInputDialog(
        frame, "Enter Roll Number to Delete:"
    );

    if (rollText != null && !rollText.trim().isEmpty()) {

        try {
            int roll = Integer.parseInt(rollText);
            Student studentToDelete = null;

            for (Student s : sm.students) {
                if (s.rollNumber == roll) {
                    studentToDelete = s;
                    break;
                }
            }

            if (studentToDelete != null) {
                sm.students.remove(studentToDelete);
                sm.saveStudents();

                JOptionPane.showMessageDialog(
                    frame, "Student Deleted Successfully!"
                );
            } else {
                JOptionPane.showMessageDialog(
                    frame, "Student Not Found!"
                );
            }

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(
                frame, "Please enter a valid roll number!"
            );
        }
    }
});

        JButton displayButton = new JButton("Display Students");
        displayButton.setBounds(200, 345, 150, 35);
        frame.add(displayButton);
        
displayButton.addActionListener(e -> {

    if (sm.students.isEmpty()) {

        JOptionPane.showMessageDialog(
            frame, "No Students Found!"
        );

    } else {

        StringBuilder details = new StringBuilder();

        for (Student s : sm.students) {

            details.append("Name: ").append(s.name)
                   .append("\nRoll Number: ").append(s.rollNumber)
                   .append("\nCourse: ").append(s.course)
                   .append("\n----------------------\n");
        }

        JOptionPane.showMessageDialog(
            frame, details.toString(), 
            "All Students", JOptionPane.INFORMATION_MESSAGE
        );
    }
});

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}

