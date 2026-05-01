package com.example.library.service;

import com.example.library.model.Author;
import com.example.library.model.Book;
import com.example.library.repository.AuthorRepository;
import com.example.library.repository.BookRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class LibraryService {
    
    private final AuthorRepository authorRepository;
    private final BookRepository bookRepository;

    public LibraryService(AuthorRepository authorRepository, BookRepository bookRepository) {
        this.authorRepository = authorRepository;
        this.bookRepository = bookRepository;
    }

    public List<Book> getAllBooks() {
        return bookRepository.findAllBooksWithAuthors();
    }

    public List<Author> getAllAuthors() {
        return authorRepository.findAll();
    }

    public Book saveBook(Book book) {
        return bookRepository.save(book);
    }
    
    public Author saveAuthor(Author author) {
        return authorRepository.save(author);
    }

    public Book getBookById(Long id) {
        return bookRepository.findById(id).orElse(null);
    }

    public void updateBook(Long id, String newTitle, Long authorId) {
        Optional<Book> bookOpt = bookRepository.findById(id);
        Optional<Author> authorOpt = authorRepository.findById(authorId);
        
        if (bookOpt.isPresent() && authorOpt.isPresent()) {
            Book book = bookOpt.get();
            book.setTitle(newTitle);
            book.setAuthor(authorOpt.get());
            bookRepository.save(book);
        } else {
            throw new IllegalArgumentException("Invalid book or author ID");
        }
    }
}