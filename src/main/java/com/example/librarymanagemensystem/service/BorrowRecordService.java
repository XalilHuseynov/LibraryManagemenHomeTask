package com.example.librarymanagemensystem.service;


import com.example.librarymanagemensystem.dto.BorrowRecordRequestDto;
import com.example.librarymanagemensystem.dto.BorrowRecordResponseDto;
import com.example.librarymanagemensystem.exception.custom.BookAlreadyBorrowedException;
import com.example.librarymanagemensystem.exception.custom.BookAlreadyReturnedException;
import com.example.librarymanagemensystem.exception.custom.BookNotFoundException;
import com.example.librarymanagemensystem.mapper.BorrowRecordMapper;
import com.example.librarymanagemensystem.model.Book;
import com.example.librarymanagemensystem.model.BorrowRecord;
import com.example.librarymanagemensystem.repository.BookRepository;
import com.example.librarymanagemensystem.repository.BorrowRecordRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class BorrowRecordService {
    private final BorrowRecordRepository borrowRecordRepository;
    private final BorrowRecordMapper borrowRecordMapper;
    private final BookRepository bookRepository;

    public BorrowRecordService(BorrowRecordRepository borrowRecordRepository, BorrowRecordMapper borrowRecordMapper, BookRepository bookRepository) {
        this.borrowRecordRepository = borrowRecordRepository;
        this.borrowRecordMapper = borrowRecordMapper;
        this.bookRepository = bookRepository;
    }

    public List<BorrowRecordResponseDto> findAll() {
        return borrowRecordRepository.findAll().stream()
                .map(borrowRecordMapper::toDto)
                .collect(Collectors.toList());
    }

    public BorrowRecordResponseDto findById(Long id) {
        return borrowRecordMapper.toDto(borrowRecordRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Borrow record not found with ID : " + id)));
    }

    public void delete(Long id) {
        BorrowRecord borrowRecord = borrowRecordRepository.findById(id).orElseThrow(() -> new BookAlreadyReturnedException("Record not found with ID" + id));
        Book book = bookRepository.findById(borrowRecord.getBookId()).orElseThrow(() -> new BookNotFoundException("Book not found with ID " + borrowRecord.getBookId()));
        book.setAvailable(true);
        bookRepository.save(book);
        borrowRecordRepository.deleteById(id);
    }

    public BorrowRecordResponseDto create(BorrowRecordRequestDto borrowRecordRequestDto) {
        BorrowRecord newBorrowRecord = borrowRecordMapper.toEntity(borrowRecordRequestDto);
        Book book = bookRepository.findById(newBorrowRecord.getBookId()).orElseThrow(() -> new BookNotFoundException("Book not found with ID : " + newBorrowRecord.getBookId()));
        if (!book.isAvailable()) {
            throw new BookAlreadyBorrowedException("Book is already borrowed ! ");
        }
        book.setAvailable(false);
        bookRepository.save(book);
        borrowRecordRepository.save(newBorrowRecord);
        return borrowRecordMapper.toDto(newBorrowRecord);
    }

    public BorrowRecordResponseDto update(Long id, BorrowRecordRequestDto borrowRecordRequestDto) {
        BorrowRecord existing = borrowRecordRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Borrow record not found with ID : " + id));
        existing.setBorrowerName(borrowRecordRequestDto.getBorrowerName());
        existing.setBorrowDate(borrowRecordRequestDto.getBorrowDate());
        existing.setReturnDate(borrowRecordRequestDto.getReturnDate());
        existing.setBookId(borrowRecordRequestDto.getBookId());
        borrowRecordRepository.save(existing);
        return borrowRecordMapper.toDto(existing);
    }


}
