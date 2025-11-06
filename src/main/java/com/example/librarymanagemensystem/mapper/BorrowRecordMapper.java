package com.example.librarymanagemensystem.mapper;


import com.example.librarymanagemensystem.dto.BorrowRecordRequestDto;
import com.example.librarymanagemensystem.dto.BorrowRecordResponseDto;
import com.example.librarymanagemensystem.model.BorrowRecord;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface BorrowRecordMapper {

    BorrowRecord toEntity(BorrowRecordRequestDto borrowRecordRequestDto);
    BorrowRecordResponseDto toDto(BorrowRecord borrowRecord);

}
