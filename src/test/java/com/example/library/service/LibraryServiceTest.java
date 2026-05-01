package com.example.library.service;

import com.example.library.model.Author;
import com.example.library.model.Book;
import com.example.library.repository.AuthorRepository;
import com.example.library.repository.BookRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class LibraryServiceTest {

    @Mock
    private BookRepository bookRepository;

    @Mock
    private AuthorRepository authorRepository;

    @InjectMocks
    private LibraryService libraryService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testGetAllBooks() {
        Book book1 = new Book("Book 1", new Author("Author 1"));
        when(bookRepository.findAllBooksWithAuthors()).thenReturn(Arrays.asList(book1));

        List<Book> result = libraryService.getAllBooks();

        assertEquals(1, result.size());
        assertEquals("Book 1", result.get(0).getTitle());
        verify(bookRepository, times(1)).findAllBooksWithAuthors();
    }

    @Test
    void testUpdateBook_Success() {
        Author author = new Author("Author 1");
        author.setId(1L);
        Book book = new Book("Old Title", author);
        book.setId(1L);

        when(bookRepository.findById(1L)).thenReturn(Optional.of(book));
        when(authorRepository.findById(1L)).thenReturn(Optional.of(author));

        libraryService.updateBook(1L, "New Title", 1L);

        assertEquals("New Title", book.getTitle());
        verify(bookRepository, times(1)).save(book);
    }

    @Test
    void testUpdateBook_ThrowsException() {
        when(bookRepository.findById(1L)).thenReturn(Optional.empty());
        when(authorRepository.findById(1L)).thenReturn(Optional.of(new Author()));

        assertThrows(IllegalArgumentException.class, () -> {
            libraryService.updateBook(1L, "New Title", 1L);
        });
    }
}