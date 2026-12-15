package com.techforge.studentupdatedelete.model;

public class Student {
    private int student_id;
    private String full_name;
    private String email;
    private int age;
    private String course;

    public Student() {
    }

    public Student(int student_id, String full_name,
                   String email, int age, String course) {
        this.student_id = student_id;
        this.full_name = full_name;
        this.email = email;
        this.age = age;
        this.course = course;
    }

    public int getStudent_id() {
        return student_id;
    }

    public void setStudent_id(int student_id) {
        this.student_id = student_id;
    }

    public String getFull_name() {
        return full_name;
    }

    public void setFull_name(String full_name) {
        this.full_name = full_name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }
}