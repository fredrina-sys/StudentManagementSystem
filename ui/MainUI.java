package ui;

import java.awt.*;
import javax.swing.*;
import model.Student;
import service.StudentService;

public class MainUI {

    private StudentService service = new StudentService();
    private JTextArea displayArea;

    public void createUI() {

        JFrame frame = new JFrame("Student Management System");
        frame.setSize(650, 500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        // INPUT PANEL
        JPanel inputPanel = new JPanel(new GridLayout(4, 2, 10, 10));

        JTextField nameField = new JTextField();
        JTextField rollField = new JTextField();
        JTextField courseField = new JTextField();

        inputPanel.setBorder(BorderFactory.createTitledBorder("Enter Details"));

        inputPanel.add(new JLabel("Name:"));
        inputPanel.add(nameField);
        inputPanel.add(new JLabel("Roll No:"));
        inputPanel.add(rollField);
        inputPanel.add(new JLabel("Course:"));
        inputPanel.add(courseField);

        JButton addBtn = new JButton("Add");
        JButton searchBtn = new JButton("Search");

        inputPanel.add(addBtn);
        inputPanel.add(searchBtn);

        // DISPLAY AREA
        displayArea = new JTextArea();
        displayArea.setEditable(false);
        displayArea.setFont(new Font("Monospaced", Font.PLAIN, 13));
        JScrollPane scrollPane = new JScrollPane(displayArea);

        // BUTTON PANEL
        JPanel bottomPanel = new JPanel();

        JButton showBtn = new JButton("Show All");
        JButton deleteBtn = new JButton("Delete");
        JButton changeCollegeBtn = new JButton("Change College");

        bottomPanel.add(showBtn);
        bottomPanel.add(deleteBtn);
        bottomPanel.add(changeCollegeBtn);

        frame.add(inputPanel, BorderLayout.NORTH);
        frame.add(scrollPane, BorderLayout.CENTER);
        frame.add(bottomPanel, BorderLayout.SOUTH);

        // ================= EVENTS =================

        // ADD
        addBtn.addActionListener(e -> {
            try {
                String name = nameField.getText().trim();
                String course = courseField.getText().trim();

                if (name.isEmpty() || rollField.getText().isEmpty() || course.isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "Fill all fields!");
                    return;
                }

                int roll = Integer.parseInt(rollField.getText());

                service.addStudent(new Student(name, roll, course));

                displayArea.setText("✅ Student Added Successfully!\n");

                nameField.setText("");
                rollField.setText("");
                courseField.setText("");

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(frame, "Invalid Input!");
            }
        });

        // SHOW ALL
        showBtn.addActionListener(e -> {
            displayArea.setText("=== Student List ===\n\n");
            for (Student s : service.getAllStudents()) {
                displayArea.append(s.getDetails() + "\n");
            }
        });

        // SEARCH (FIXED)
        searchBtn.addActionListener(e -> {
            try {
                String rollText = rollField.getText().trim();

                if (rollText.isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "Enter Roll Number!");
                    return;
                }

                int roll = Integer.parseInt(rollText);
                Student s = service.searchStudent(roll);

                if (s != null) {
                    displayArea.setText("=== Search Result ===\n\n");
                    displayArea.append(s.getDetails());
                } else {
                    displayArea.setText("❌ Student not found!");
                }

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame, "Invalid Roll Number!");
            }
        });

        // DELETE
        deleteBtn.addActionListener(e -> {
            try {
                int roll = Integer.parseInt(rollField.getText());
                boolean removed = service.deleteStudent(roll);

                if (removed)
                    displayArea.setText("✅ Student Deleted!");
                else
                    displayArea.setText("❌ Not Found!");

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(frame, "Enter valid roll!");
            }
        });

        // CHANGE COLLEGE
        changeCollegeBtn.addActionListener(e -> {
            String newCollege = JOptionPane.showInputDialog("Enter new college:");
            if (newCollege != null && !newCollege.trim().isEmpty()) {
                Student.setCollegeName(newCollege);
                displayArea.setText("🎓 College updated to: " + newCollege);
            }
        });

        frame.setVisible(true);
    }
}