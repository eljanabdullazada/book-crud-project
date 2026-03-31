package org.eljan.bookcrudproject.service;

import org.eljan.bookcrudproject.entity.Book;
import org.eljan.bookcrudproject.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.ResponseStatus;

import java.util.List;
import java.util.Optional;

@Service
public class BookService {
    @Autowired
    public final BookRepository bookRepository;

    public BookService(BookRepository bookRepository){
        this.bookRepository = bookRepository;
    }

    public List<Book> getAllBooks(){
        return bookRepository.findAll();
    }

    public Optional<Book> getBookById(Long id){
        return bookRepository.findById(id);
    }

    public Book addBook(Book book){
        bookRepository.save(book);
        return book;
    }

    public Optional<Book> updateBook(Long id, Book newBook){
        Optional<Book> optionalBook = bookRepository.findById(id);

        if(optionalBook.isPresent()){ // need to make sure book exists before using it
            Book currentBook = optionalBook.get();
            currentBook.setTitle(newBook.getTitle());
            currentBook.setAuthor(newBook.getAuthor());
            return Optional.of(bookRepository.save(currentBook));
        } else{
            return Optional.empty(); // book is not found
        }
    }

    public boolean deleteBook(Long id){
        if(bookRepository.existsById(id)){
            bookRepository.deleteById(id);
            return true;
        } else{
            return false;
        }
    }
}
