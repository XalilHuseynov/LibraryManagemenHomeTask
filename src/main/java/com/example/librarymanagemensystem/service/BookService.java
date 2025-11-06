package com.example.librarymanagemensystem.service;


import com.example.librarymanagemensystem.dto.BookRequestDto;
import com.example.librarymanagemensystem.dto.BookResponseDto;
import com.example.librarymanagemensystem.exception.custom.BookAlreadyBorrowedException;
import com.example.librarymanagemensystem.exception.custom.BookNotFoundException;
import com.example.librarymanagemensystem.mapper.BookMapper;
import com.example.librarymanagemensystem.model.Book;
import com.example.librarymanagemensystem.repository.BookRepository;
import com.example.librarymanagemensystem.repository.BorrowRecordRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class BookService {
    private final BookRepository bookRepository;
    private final BookMapper bookMapper;

    public BookService(BookRepository bookRepository, BookMapper bookMapper, BorrowRecordRepository borrowRecordRepository) {
        this.bookRepository = bookRepository;
        this.bookMapper = bookMapper;
    }

    public List<BookResponseDto> findAll() {
        return bookRepository.findAll().stream()
                .map(bookMapper::toDto)
                .collect(Collectors.toList());
    }

    public BookResponseDto findById(Long id) {
        return bookMapper.toDto(bookRepository.findById(id).orElseThrow(() -> new BookNotFoundException("Book not found with ID " + id)));
    }

    public void delete(Long id) {
        Book book = bookRepository.findById(id).orElseThrow(() -> new BookNotFoundException("Book not found with ID : " + id));
        if (!book.isAvailable()) {
            throw new BookAlreadyBorrowedException("Book is borrowed. Deletion is not Successful !");
        }
        bookRepository.deleteById(id);
    }

    public BookResponseDto create(BookRequestDto bookRequestDto) {
        Book newBook = bookMapper.toEntity(bookRequestDto);
        newBook.setAvailable(true);
        bookRepository.save(newBook);
        return bookMapper.toDto(newBook);
    }

    public BookResponseDto update(Long id, BookRequestDto bookRequestDto) {
        Book existing = bookRepository.findById(id).orElseThrow(() -> new BookNotFoundException("Book not found with ID : " + id));
        existing.setTitle(bookRequestDto.getTitle());
        existing.setPrice(bookRequestDto.getPrice());
        existing.setGenre(bookRequestDto.getGenre());
        existing.setAuthorId(bookRequestDto.getAuthorId());
        bookRepository.save(existing);
        return bookMapper.toDto(existing);
    }


}
