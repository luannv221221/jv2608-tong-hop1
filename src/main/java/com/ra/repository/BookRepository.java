package com.ra.repository;

import com.ra.model.Book;

import java.util.List;

public interface BookRepository {
    List<Book> findAll();
    Book findById(int id);
    Book add(Book book);
    Book update(Book book);
    void delete(int id);
}
