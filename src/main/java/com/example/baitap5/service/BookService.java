package com.example.baitap5.service;

import com.example.baitap5.model.Book;
import com.example.baitap5.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {

    private final BookRepository repo;

    public BookService(BookRepository repo) {
        this.repo = repo;
    }

    public List<Book> getAll() {
        return repo.findAll();
    }

    public Book getById(Long id) {
        return repo.findById(id).orElse(null);
    }

    public Book save(Book b) {
        return repo.save(b);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}