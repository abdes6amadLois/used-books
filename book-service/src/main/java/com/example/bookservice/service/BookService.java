package com.example.bookservice.service;

import com.example.bookservice.model.Book;
import com.example.bookservice.repository.BookRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BookService {

    private final BookRepository repository;

    // CREATE
    public Book add(Book book) {
        return repository.save(book);
    }

    // READ ALL
    public List<Book> getAll() {
        return repository.findAll();
    }

    // READ ONE
    public Book getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Book not found with id: " + id));
    }

    // UPDATE
    public Book update(Long id, Book newBook) {
        Book existing = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Book not found with id: " + id));

        existing.setTitle(newBook.getTitle());
        existing.setAuthor(newBook.getAuthor());
        existing.setPrice(newBook.getPrice());
        existing.setDescription(newBook.getDescription());
        existing.setState(newBook.getState());
        existing.setLanguage(newBook.getLanguage());
        existing.setPhotoUrl(newBook.getPhotoUrl());
        existing.setStoreId(newBook.getStoreId());

        return repository.save(existing);
    }

    // DELETE
    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Book not found with id: " + id);
        }
        repository.deleteById(id);
    }
}
