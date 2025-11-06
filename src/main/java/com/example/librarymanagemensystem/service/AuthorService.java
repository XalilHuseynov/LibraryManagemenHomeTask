package com.example.librarymanagemensystem.service;


import com.example.librarymanagemensystem.dto.AuthorRequestDto;
import com.example.librarymanagemensystem.dto.AuthorResponseDto;
import com.example.librarymanagemensystem.exception.custom.AuthorHasBooksException;
import com.example.librarymanagemensystem.mapper.AuthorMapper;
import com.example.librarymanagemensystem.model.Author;
import com.example.librarymanagemensystem.repository.AuthorRepository;
import com.example.librarymanagemensystem.repository.BookRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class AuthorService {
    private final AuthorRepository authorRepository;
    private final AuthorMapper authorMapper;
    private final BookRepository bookRepository;

    public AuthorService(AuthorRepository authorRepository, AuthorMapper authorMapper, BookRepository bookRepository) {
        this.authorRepository = authorRepository;
        this.authorMapper = authorMapper;
        this.bookRepository = bookRepository;
    }

    public List<AuthorResponseDto> findAll() {

        return authorRepository.findAll().stream()
                .map(authorMapper::toDto)
                .collect(Collectors.toList());
    }

    public AuthorResponseDto findById(Long id) {
        return authorMapper.toDto(authorRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Author not found with ID : " + id)));
    }

    public void delete(Long id) {
        if (bookRepository.findAll().stream().anyMatch(book -> book.getAuthorId().equals(id))) {
            throw new AuthorHasBooksException("Author has book. Deletion is not successful !");
        }
        authorRepository.deleteById(id);
    }

    public AuthorResponseDto create(AuthorRequestDto authorRequestDto) {
        Author createdAuthor = authorMapper.toEntity(authorRequestDto);
        authorRepository.save(createdAuthor);
        return authorMapper.toDto(createdAuthor);
    }

    public AuthorResponseDto update(Long id, AuthorRequestDto authorRequestDto) {
        Author existing = authorRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Book not found with ID : " + id));
        existing.setEmail(authorRequestDto.getEmail());
        existing.setName(authorRequestDto.getName());
        authorRepository.save(existing);
        return authorMapper.toDto(existing);
    }


}
