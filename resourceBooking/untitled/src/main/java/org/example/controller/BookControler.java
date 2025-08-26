package org.example.controller;
import org.modal.Book;
import org.springframework.http.ResponseEntity;
import java.util.List;


@RestController
@RequestMapping("/api/books")
public class BookControler {

    private final BookService bookService;

    public BookControler(BookService bookService)
    {
        this.bookService=bookService;
    }

    @GetMapping
    public List<Book> getAllBooks(){
        return bookService.getAllBooks();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Book> getBookById (@PathVariable Long id){
        return ResponseEntity.ok(bookService.getBookById(id));
    }

    @PostMapping
    public ResponseEntity<Book> createBook(@PathVariable Long id, @RequestBody Book bookDetails){
    return ResponseEntity.ok(bookService.updateBook(id,bookDetails));
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> deleteBook(@PathVariable Long id){
        bookService.deleteBook(id);
        return ResponseEntity.ok("Book deleted succesfully");
    }


}
