package exalt.library.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import exalt.library.entity.Book;
import exalt.library.service.BookService;

@RestController
public class BookController {
    
    @Autowired
    private BookService service;

    @GetMapping("/books")
    public List<Book> getAllBooks(){
        return this.service.getAllBooks();
    }

    @GetMapping("/books/{id}")
    public Book getBookById(@PathVariable Long id){
        return this.service.findBookById(id);
    }

    @GetMapping("/books/author_{id}")
    public List<Book> getBooksByAuthorId(@PathVariable Long id){
        return this.service.getBookByAuthorId(id);
    }

    @GetMapping("/book/join")
    public List<Book> joinBooksAuthors(){
        return this.service.joinBookAuthor();
    }

    @GetMapping("/books/published_in_{year}")
    public List<Book> findBooksPublishedIn(@PathVariable Integer year){
        return this.service.findBooksPublishedIn(year);
    }

}
