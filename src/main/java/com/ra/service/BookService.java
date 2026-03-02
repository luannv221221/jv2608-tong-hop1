package com.ra.service;

import com.ra.model.Book;

import java.util.List;

public interface BookService {
    List<Book> getAll();
    Book getById(int id);
    Book create(Book book);
    Book update(Book book);
    void deleteById(int id);
}
