package com.example.library.controller;

import com.example.library.model.Author;
import com.example.library.model.Book;
import com.example.library.service.LibraryService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/books")
public class LibraryController {

    private final LibraryService libraryService;

    public LibraryController(LibraryService libraryService) {
        this.libraryService = libraryService;
    }

    @GetMapping
    public String listBooks(Model model) {
        model.addAttribute("books", libraryService.getAllBooks());
        return "list-books";
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("authors", libraryService.getAllAuthors());
        return "add-book";
    }

    @PostMapping("/add")
    public String addBook(@RequestParam String title, @RequestParam Long authorId, Model model) {
        try {
            Author author = new Author();
            author.setId(authorId);
            Book book = new Book(title, author);
            libraryService.saveBook(book);
        } catch (Exception e) {
            model.addAttribute("error", "Error processing request: Integrity violation.");
            model.addAttribute("authors", libraryService.getAllAuthors());
            return "add-book";
        }
        return "redirect:/books";
    }

    @GetMapping("/update/{id}")
    public String showUpdateForm(@PathVariable Long id, Model model) {
        Book book = libraryService.getBookById(id);
        if (book != null) {
            model.addAttribute("book", book);
            model.addAttribute("authors", libraryService.getAllAuthors());
            return "update-book";
        }
        return "redirect:/books";
    }

    @PostMapping("/update/{id}")
    public String updateBook(@PathVariable Long id, @RequestParam String title, @RequestParam Long authorId, Model model) {
        try {
            libraryService.updateBook(id, title, authorId);
        } catch (Exception e) {
            model.addAttribute("error", "Error updating book.");
            Book book = libraryService.getBookById(id);
            model.addAttribute("book", book);
            model.addAttribute("authors", libraryService.getAllAuthors());
            return "update-book";
        }
        return "redirect:/books";
    }
}