package model;

public class Student {

    private String name;
    private int rollNo;
    private String course;

    // Static variable (CORE REQUIREMENT)
    private static String collegeName = "St. Mary's College";

    public Student(String name, int rollNo, String course) {
        this.name = name;
        this.rollNo = rollNo;
        this.course = course;
    }

    // Getters
    public String getName() { return name; }
    public int getRollNo() { return rollNo; }
    public String getCourse() { return course; }

    // Static methods
    public static String getCollegeName() {
        return collegeName;
    }

    public static void setCollegeName(String college) {
        collegeName = college;
    }

    // Display format
    public String getDetails() {
        return "Name: " + name +
               ", Roll: " + rollNo +
               ", Course: " + course +
               ", College: " + collegeName;
    }
}