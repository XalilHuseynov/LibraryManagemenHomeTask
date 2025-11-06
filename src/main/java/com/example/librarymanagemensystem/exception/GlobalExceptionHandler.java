package com.example.librarymanagemensystem.exception;


import com.example.librarymanagemensystem.exception.custom.AuthorHasBooksException;
import com.example.librarymanagemensystem.exception.custom.BookAlreadyBorrowedException;
import com.example.librarymanagemensystem.exception.custom.BookAlreadyReturnedException;
import com.example.librarymanagemensystem.exception.custom.BookNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleGeneralException(Exception e){
        ErrorResponse errorResponse = new ErrorResponse(HttpStatus.INTERNAL_SERVER_ERROR.value(), LocalDate.now(),e.getMessage(),"General error handled...");
        return new ResponseEntity<>(errorResponse, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String,String>> handleValidation(MethodArgumentNotValidException e){
        Map<String,String> errors = new HashMap<>();
        e.getBindingResult().getFieldErrors().forEach(error->errors.put(error.getField(),error.getDefaultMessage()));
        return new ResponseEntity<>(errors,HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(AuthorHasBooksException.class)
    public ResponseEntity<ErrorResponse> handleAuthor(AuthorHasBooksException e){
        ErrorResponse errorResponse = new ErrorResponse(HttpStatus.FORBIDDEN.value(),LocalDate.now(),e.getMessage(),"Author has books !");
        return new ResponseEntity<>(errorResponse,HttpStatus.FORBIDDEN);
    }

    @ExceptionHandler(BookAlreadyBorrowedException.class)
    public ResponseEntity<ErrorResponse> handleAlreadyBorrowed(BookAlreadyBorrowedException e){
        ErrorResponse errorResponse = new ErrorResponse(HttpStatus.FORBIDDEN.value(), LocalDate.now(),e.getMessage(),"Problem with BOOK availability !");
        return new ResponseEntity<>(errorResponse,HttpStatus.FORBIDDEN);
    }

    @ExceptionHandler(BookNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleBookNotFound(BookNotFoundException e){
        ErrorResponse errorResponse = new ErrorResponse(HttpStatus.NOT_FOUND.value(), LocalDate.now(),e.getMessage(),"Problem with book ID");
        return new ResponseEntity<>(errorResponse,HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(BookAlreadyReturnedException.class)
    public ResponseEntity<ErrorResponse> handleAlreadyReturned(BookAlreadyReturnedException e){
        ErrorResponse errorResponse = new ErrorResponse(HttpStatus.FORBIDDEN.value(), LocalDate.now(),e.getMessage(),"cause : book is already returned !");
        return new ResponseEntity<>(errorResponse,HttpStatus.FORBIDDEN);
    }


}
