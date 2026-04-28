package com.example.registration.dto;

import com.example.registration.model.DsaTopic;
import com.example.registration.model.Gender;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public class StudentRegistrationRequest {

    @NotBlank(message = "name is required")
    private String name;

    @NotNull(message = "dob is required")
    private LocalDate dob;

    @NotNull(message = "gender is required")
    private Gender gender;

    @NotBlank(message = "course is required")
    private String course;

    @NotBlank(message = "email is required")
    @Email(message = "email format is invalid")
    private String email;

    private DsaTopic favoriteDsaTopic;

    @Min(value = 0, message = "problemsSolved must be 0 or more")
    private Integer problemsSolved;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public LocalDate getDob() {
        return dob;
    }

    public void setDob(LocalDate dob) {
        this.dob = dob;
    }

    public Gender getGender() {
        return gender;
    }

    public void setGender(Gender gender) {
        this.gender = gender;
    }

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public DsaTopic getFavoriteDsaTopic() {
        return favoriteDsaTopic;
    }

    public void setFavoriteDsaTopic(DsaTopic favoriteDsaTopic) {
        this.favoriteDsaTopic = favoriteDsaTopic;
    }

    public Integer getProblemsSolved() {
        return problemsSolved;
    }

    public void setProblemsSolved(Integer problemsSolved) {
        this.problemsSolved = problemsSolved;
    }
}
