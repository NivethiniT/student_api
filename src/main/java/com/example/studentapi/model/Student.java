package com.example.studentapi.model;

public class Student {
    private Long id;
    private String name;
    private String email;
    private String course;
    private int age;
    private String gender;
    private String phoneNumber;
    private String address;
    private String admissionDate;
    private double marks;

    public Student() {}

    public Student(Long id, String name, String email, String course, int age, String gender, String phoneNumber, String address, String admissionDate, double marks) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.course = course;
        this.age = age;
        this.gender = gender;
        this.phoneNumber = phoneNumber;
        this.address = address;
        this.admissionDate = admissionDate;
        this.marks = marks;
    }

    // Getters & Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getCourse() { return course; }
    public void setCourse(String course) { this.course = course; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }

    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getAdmissionDate() { return admissionDate; }
    public void setAdmissionDate(String admissionDate) { this.admissionDate = admissionDate; }

    public double getMarks() { return marks; }
    public void setMarks(double marks) { this.marks = marks; }
}
