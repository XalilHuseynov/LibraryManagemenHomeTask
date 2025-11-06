package com.example.librarymanagemensystem.controller;


import com.example.librarymanagemensystem.dto.BorrowRecordRequestDto;
import com.example.librarymanagemensystem.dto.BorrowRecordResponseDto;
import com.example.librarymanagemensystem.service.BorrowRecordService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/borrow")
public class BorrowRecordController {

    private final BorrowRecordService borrowRecordService;

    public BorrowRecordController(BorrowRecordService borrowRecordService) {
        this.borrowRecordService = borrowRecordService;
    }

    @GetMapping
    public ResponseEntity<List<BorrowRecordResponseDto>> getAll() {
        return ResponseEntity.ok(borrowRecordService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<BorrowRecordResponseDto> getById(@PathVariable Long id){
        return ResponseEntity.ok(borrowRecordService.findById(id));
    }

    //Borrow return
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        borrowRecordService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping
    public ResponseEntity<BorrowRecordResponseDto> create(@Valid @RequestBody BorrowRecordRequestDto borrowRecordRequestDto){
        return ResponseEntity.status(HttpStatus.CREATED).body(borrowRecordService.create(borrowRecordRequestDto));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<BorrowRecordResponseDto> update(@PathVariable Long id,@Valid @RequestBody BorrowRecordRequestDto borrowRecordRequestDto){
        BorrowRecordResponseDto updated = borrowRecordService.update(id,borrowRecordRequestDto);
        return ResponseEntity.ok(updated);
    }



}
