package org.example.service;

import org.modal.Book;
import org.repository.BookRepository;

import java.util.List;

public class BookService {

    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository){
        this.bookRepository=bookRepository;
    }

    public List<Book> getAllBooks(){
        return bookRepository.findAll();
    }

    public Book getBookById(Long id){
        return bookRepository.findById().orElseThrow(()-> new RuntimeException("Book not found"));
    }

    public Book createBook(Book book){
        return bookRepository.save(book);
    }

    public Book updateBook(Long id, Book BookDetails){
        Book book =  getBookById(id);
        book.setTitle(bookDetails.getTitle());
        book.setAuthor(bookDetails.getAuthor());
        book.setPublishYear(bookDetails.getPublishYear());
        book.setGenre(bookDetails.getGenre());
        return bookRepository.save(book);


    }

    public void deleteBook(Long id){
        bookRepository.deleteById(id);
    }
}
