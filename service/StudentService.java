package service;

import java.io.*;
import java.util.*;
import model.Student;

public class StudentService {

    private ArrayList<Student> students = new ArrayList<>();
    private final String FILE_NAME = "students.txt";

    public StudentService() {
        loadFromFile();
    }

    public void addStudent(Student s) {
        students.add(s);
        saveToFile();
    }

    public ArrayList<Student> getAllStudents() {
        return students;
    }

    public Student searchStudent(int rollNo) {
        for (Student s : students) {
            if (s.getRollNo() == rollNo) return s;
        }
        return null;
    }

    public boolean deleteStudent(int rollNo) {
        boolean removed = students.removeIf(s -> s.getRollNo() == rollNo);
        if (removed) saveToFile();
        return removed;
    }

    // 🔥 Save to file
    private void saveToFile() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(FILE_NAME))) {
            for (Student s : students) {
                pw.println(s.getName() + "," + s.getRollNo() + "," + s.getCourse());
            }
        } catch (Exception e) {
            System.out.println("Error saving file");
        }
    }

    // 🔥 Load from file
    private void loadFromFile() {
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                students.add(new Student(data[0], Integer.parseInt(data[1]), data[2]));
            }
        } catch (Exception e) {
            // first run, file may not exist
        }
    }
}