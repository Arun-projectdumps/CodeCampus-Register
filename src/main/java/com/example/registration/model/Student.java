package com.example.registration.model;

import java.time.LocalDate;

public class Student {
    private Long id;
    private String name;
    private LocalDate dob;
    private Gender gender;
    private String course;
    private String email;
    private DsaTopic favoriteDsaTopic;
    private int problemsSolved;

    public Student(
            Long id,
            String name,
            LocalDate dob,
            Gender gender,
            String course,
            String email,
            DsaTopic favoriteDsaTopic,
            int problemsSolved
    ) {
        this.id = id;
        this.name = name;
        this.dob = dob;
        this.gender = gender;
        this.course = course;
        this.email = email;
        this.favoriteDsaTopic = favoriteDsaTopic;
        this.problemsSolved = problemsSolved;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public LocalDate getDob() {
        return dob;
    }

    public Gender getGender() {
        return gender;
    }

    public String getCourse() {
        return course;
    }

    public String getEmail() {
        return email;
    }

    public DsaTopic getFavoriteDsaTopic() {
        return favoriteDsaTopic;
    }

    public int getProblemsSolved() {
        return problemsSolved;
    }
}
