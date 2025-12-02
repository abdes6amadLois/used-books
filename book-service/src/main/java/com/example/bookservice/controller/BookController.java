package com.example.bookservice.controller;

import com.example.bookservice.model.Book;
import com.example.bookservice.service.BookService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/books")
@RequiredArgsConstructor
public class BookController {

    private final BookService service;

    // CREATE
    @PostMapping
    public Book create(@RequestBody Book book) {
        return service.add(book);
    }

    // READ ALL
    @GetMapping
    public List<Book> all() {
        return service.getAll();
    }

    // READ ONE
    @GetMapping("/{id}")
    public Book getOne(@PathVariable Long id) {
        return service.getById(id);
    }

    // UPDATE
    @PutMapping("/{id}")
    public Book update(
            @PathVariable Long id,
            @RequestBody Book book
    ) {
        return service.update(id, book);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}

