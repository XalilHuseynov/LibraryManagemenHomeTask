package com.example.librarymanagemensystem.dto;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class BookRequestDto {

    @NotBlank(message = "title can't be empty or null")
    private String title;

    @NotBlank(message = "genre can't be empty or null")
    private String genre;

    @DecimalMin(value = "0.01",message = "price can't be below 1 cent")
    @DecimalMax(value="10001",message = "price can't exceed 10000 ")
    private double price;

    private Long authorId;
}
