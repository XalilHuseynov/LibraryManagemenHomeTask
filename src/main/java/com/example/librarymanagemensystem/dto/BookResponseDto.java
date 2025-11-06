package com.example.librarymanagemensystem.dto;

import lombok.Data;

@Data
public class BookResponseDto {
    private Long id;
    private String title;
    private String genre;
    private double price;
    private boolean available;
}