package com.ra.repository;

import com.ra.model.Book;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
@Repository
public class BookRepositoryImpl implements BookRepository {
    private List<Book> bookList = new ArrayList<>();
    BookRepositoryImpl() {
        bookList.add(new Book(1,"Truyen Kieu",100));
        bookList.add(new Book(2,"Lao Hac",100));
        bookList.add(new Book(3,"Vo Nhat",100));
    }
    @Override
    public List<Book> findAll() {
        return bookList;
    }

    @Override
    public Book findById(int id) {
        for (Book book : bookList) {
            if (book.getId() == id) {
                return book;
            }
        }
        return null;
    }

    @Override
    public Book add(Book book) {
        bookList.add(book);
        return book;
    }

    @Override
    public Book update(Book book) {
        for (Book book1 : bookList) {
           if (book1.getId() == book.getId()) {

               book1.setTitle(book.getTitle());
               book1.setPrice(book.getPrice());
               return book1;
           }
        }
        return null;
    }

    @Override
    public void delete(int id) {
        bookList.removeIf(book -> book.getId() == id);
    }
}
