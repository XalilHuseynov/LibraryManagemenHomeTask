package com.example.librarymanagemensystem.dto;

import lombok.Data;

import java.time.LocalDate;
@Data
public class BorrowRecordResponseDto {
    private Long Id;
    private String borrowerName;
    private LocalDate returnDate;
    private LocalDate borrowDate;
}
