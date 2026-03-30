package org.eljan.bookcrudproject.controller;

import org.eljan.bookcrudproject.entity.Book;
import org.eljan.bookcrudproject.service.BookService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/books/")
public class BookController {
    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @GetMapping("all")
    public String getBooks(){
        return "just testing the application running";
    }

}
