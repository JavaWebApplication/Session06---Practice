package com.edupath.controller;


import com.edupath.model.Book;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/books")
public class BookController {
    private List<Book> bookList;

    public BookController() {
        bookList = new ArrayList<>();
        bookList.add(new Book(1, "Spring in Action", "Craig Walls", 250000));
        bookList.add(new Book(2, "Java 1", "Brian", 350000));
        bookList.add(new Book(3, "Java 2", "Brian Goe", 350000));
        bookList.add(new Book(4, "Java 3", "Mary Smith", 350000));
    }

    @GetMapping
    public String getBooks(Model model) {
        model.addAttribute("books", bookList);
        return "books";
    }

    @GetMapping("/{id}")
    public String getBookDetail(@PathVariable("id") int id, Model model) {
        Book book = bookList.stream()
                .filter(b -> b.getId() == id)
                .findFirst()
                .orElse(null);
        model.addAttribute("book", book);
        return "book-detail";
    }
}
