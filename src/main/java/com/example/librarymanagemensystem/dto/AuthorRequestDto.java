package com.example.librarymanagemensystem.dto;


import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class AuthorRequestDto {
    @NotBlank(message = "Name is invalid")
    private String name;

    @NotBlank(message = "email can't be empty or null")
    @Email(message = "email is invalid")
    private String email;

    @Max(value=2025,message = "birth year can't be higher than 2025")
    @Positive(message = "bir year can't be minus")
    private int birthYear;

}
