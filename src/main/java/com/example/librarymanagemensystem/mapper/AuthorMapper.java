package com.example.librarymanagemensystem.mapper;

import com.example.librarymanagemensystem.dto.AuthorRequestDto;
import com.example.librarymanagemensystem.dto.AuthorResponseDto;
import com.example.librarymanagemensystem.model.Author;
import org.mapstruct.Mapper;

@Mapper(componentModel="spring")
public interface AuthorMapper {

    Author toEntity(AuthorRequestDto authorRequestDto);
    AuthorResponseDto toDto(Author author);

}
