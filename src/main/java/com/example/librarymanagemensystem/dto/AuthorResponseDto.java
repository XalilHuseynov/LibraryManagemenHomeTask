package com.example.librarymanagemensystem.dto;


import lombok.Data;

@Data
public class AuthorResponseDto {
    private Long id;
    private String name;
    private String email;
    private int birthYear;
}
