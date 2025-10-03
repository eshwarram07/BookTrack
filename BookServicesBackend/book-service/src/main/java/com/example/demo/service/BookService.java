package com.example.demo.service;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.BookEntity;
import com.example.demo.repo.BookRepo;

import java.util.List;
import java.util.Optional;

@Service
public class BookService {

    @Autowired
    private BookRepo bookRepo;

    // Get all books
    public List<BookEntity> getAllBooks() {
        return bookRepo.findAll();
    }

    // Get book by ID
    public Optional<BookEntity> getBookById(Integer id) {
        return bookRepo.findById(id);
    }

    // Add new book
    public BookEntity addBook(BookEntity book) {
        return bookRepo.save(book);
    }

    // Update book details
    public BookEntity updateBook(Integer id, BookEntity updatedBook) {
        Optional<BookEntity> optionalBook = bookRepo.findById(id);
        if(optionalBook.isPresent()) {
            BookEntity book = optionalBook.get();
            book.setTitle(updatedBook.getTitle());
            book.setAuthor(updatedBook.getAuthor());
            book.setAvailableCopies(updatedBook.getAvailableCopies());
            return bookRepo.save(book);
        }
        return null;
    }

    // Delete book
    public boolean deleteBook(Integer id) {
        if(bookRepo.existsById(id)) {
            bookRepo.deleteById(id);
            return true;
        }
        return false;
    }
}

