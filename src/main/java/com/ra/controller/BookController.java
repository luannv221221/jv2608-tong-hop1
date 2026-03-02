package com.ra.controller;

import com.ra.model.Book;
import com.ra.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/books")
public class BookController {
    @Autowired
    private BookService bookService;
    @GetMapping()
    public ResponseEntity<?> findAll(){
        List<Book> books = bookService.getAll();
        return new ResponseEntity<>(books, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> findById(@PathVariable int id){
        Book book = bookService.getById(id);
        return new ResponseEntity<>(book, HttpStatus.OK);
    }
    @PostMapping()
    public ResponseEntity<?> save(@RequestBody Book book){
        Book bookNew = bookService.create(book);
        return new ResponseEntity<>(bookNew, HttpStatus.CREATED);
    }
    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable int id, @RequestBody Book book){
        if(bookService.getById(id) == null){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        Book bookUpdate = bookService.update(book);
        return new ResponseEntity<>(bookUpdate, HttpStatus.OK);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable int id){
        if(bookService.getById(id) == null){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        bookService.deleteById(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
