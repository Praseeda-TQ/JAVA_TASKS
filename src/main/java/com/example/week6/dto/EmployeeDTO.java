package com.example.week6.dto;

import jakarta.validation.constraints.*;

public class EmployeeDTO {

    @NotBlank(message = "Name cannot be blank")
    private String name;

    @Email
    private String email;

    @Min(18)
    private int age;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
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

    // Getters & Setters
}
