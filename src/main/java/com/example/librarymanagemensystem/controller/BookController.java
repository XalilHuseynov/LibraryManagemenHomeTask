package com.example.librarymanagemensystem.controller;


import com.example.librarymanagemensystem.dto.AuthorRequestDto;
import com.example.librarymanagemensystem.dto.BookRequestDto;
import com.example.librarymanagemensystem.dto.BookResponseDto;
import com.example.librarymanagemensystem.model.Book;
import com.example.librarymanagemensystem.service.BookService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/books")
public class BookController {
    private final BookService bookService;

    public BookController(BookService bookService){
        this.bookService = bookService;
    }

    @GetMapping
    public ResponseEntity<List<BookResponseDto>> getAllBooks(){
        return ResponseEntity.ok(bookService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<BookResponseDto> getBookById(@PathVariable Long id){
        return ResponseEntity.ok(bookService.findById(id));
    }

    @PostMapping
    public ResponseEntity<BookResponseDto> createBook(@Valid @RequestBody BookRequestDto bookRequestDto){
        return ResponseEntity.status(HttpStatus.CREATED).body(bookService.create(bookRequestDto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        bookService.delete(id);
        return ResponseEntity.noContent().build();
    }


    @PatchMapping("/{id}")
    public ResponseEntity<BookResponseDto> updateBook(@PathVariable Long id,@Valid @RequestBody BookRequestDto bookRequestDto){
        BookResponseDto updated = bookService.update(id,bookRequestDto);
        return ResponseEntity.ok(updated);
    }






}
