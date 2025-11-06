package com.example.librarymanagemensystem.mapper;


import com.example.librarymanagemensystem.dto.BookRequestDto;
import com.example.librarymanagemensystem.dto.BookResponseDto;
import com.example.librarymanagemensystem.model.Book;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface BookMapper {
    Book toEntity(BookRequestDto bookRequestDto);
    BookResponseDto toDto(Book book);
}
