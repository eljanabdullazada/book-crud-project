package org.eljan.bookcrudproject.controller;

import org.eljan.bookcrudproject.entity.Book;
import org.eljan.bookcrudproject.service.BookService;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.HandlerMapping;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/books")
public class BookController {
    private final BookService bookService;
    private final HandlerMapping resourceHandlerMapping;

    public BookController(BookService bookService, @Qualifier("resourceHandlerMapping") HandlerMapping resourceHandlerMapping) {
        this.bookService = bookService;
        this.resourceHandlerMapping = resourceHandlerMapping;
    }

    @GetMapping
    public List<Book> getBooks(){
        return bookService.getAllBooks();
    }

    @GetMapping("/{id}")
    public Optional<Book> getBookById(@PathVariable Long id){
        return bookService.getBookById(id);
    }

    @PostMapping
    public Book addBook(@RequestBody Book book){
        return bookService.addBook(book);
    }


    @PutMapping("{id}")
    public ResponseEntity<?> updateBook(@PathVariable Long id, @RequestBody Book newBook){
        Optional<Book> updatedBook = bookService.updateBook(id, newBook);

        if(updatedBook.isPresent()){
            return ResponseEntity.ok(updatedBook.get());
        }
        else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Book not found with the id " + id);
        }

    }

    @DeleteMapping("{id}")
    public ResponseEntity<?> deleteBook(@PathVariable Long id){
        boolean deleted = bookService.deleteBook(id);

        if(deleted == true){
            return ResponseEntity.ok("Book deleted successfully.");
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Book not found with the id: " + id);
        }
    }

}
