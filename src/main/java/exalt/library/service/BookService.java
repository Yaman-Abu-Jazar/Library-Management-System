package exalt.library.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import exalt.library.entity.Book;
import exalt.library.repository.BookRepository;

@Service
public class BookService {
    
    @Autowired
    private BookRepository repository;

    public void saveBook(Book book){
        this.repository.save(book);
    }

    public List<Book> getAllBooks(){
        return this.repository.findAll();
    }

    public Book findBookById(Long id){
        return this.repository.findById(id).orElseThrow();
    }

    public void deleteBook(Long id){
        this.repository.deleteById(id);
    }

    public List<Book> getBookByAuthorId(Long id){
        return this.repository.getBooksByAuthorId(id);
    }

    public List<Book> joinBookAuthor(){
        return this.repository.joinBookAuthor();
    }

    public List<Book> findBooksPublishedIn(Integer year){
        return this.repository.findBooksPublishedIn(year);
    }
    

}
