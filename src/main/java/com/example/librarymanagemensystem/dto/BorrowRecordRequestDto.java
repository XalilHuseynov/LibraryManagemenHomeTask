package com.example.librarymanagemensystem.dto;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import lombok.Data;

import java.time.LocalDate;

@Data
public class BorrowRecordRequestDto {

    @NotBlank(message = "borrower name can't be null or empty")
    private String borrowerName;

    @PastOrPresent(message = "borrow date can't be in future")
    private LocalDate borrowDate;

    @FutureOrPresent(message = "return date can't be in past")
    private LocalDate returnDate;

    @NotNull(message = "Book ID should be injected !")
    private Long bookId;
}
