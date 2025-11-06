package com.example.librarymanagemensystem.exception.custom;

public class BookAlreadyReturnedException extends RuntimeException {
  public BookAlreadyReturnedException(String message) {
    super(message);
  }
}
