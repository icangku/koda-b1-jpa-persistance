package com.koda.tiket.exception;

public class CategoryNotFoundException extends RuntimeException {
  public CategoryNotFoundException(long id) {
    super("Category with ID " + id + " was not found");
  }
}
