package exalt.library.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import exalt.library.entity.Book;

public interface BookRepository extends JpaRepository<Book, Long> {

    @Query(
        value="SELECT * FROM Book b WHERE b.author_id = :authorId",
        nativeQuery=true
    )
    List<Book> getBooksByAuthorId(@Param("authorId") Long id);

    @Query(
        value="SELECT b.* FROM Book b JOIN Author a ON b.author_id = a.author_id",
        nativeQuery=true
    )
    List<Book> joinBookAuthor();

    @Query("SELECT b FROM Book b WHERE (:title IS NULL OR b.title LIKE %:title%) " +
       "AND (:authorId IS NULL OR b.author.id = :authorId) " +
       "AND (:year IS NULL OR b.publishYear = :year)")
    List<Book> searchBooks(
        @Param("title") String title,
        @Param("authorId") Long authorId,
        @Param("year") Integer year
    );

    @Query(
        value="SELECT b.* FROM Book b WHERE b.publish_year = :year",
        nativeQuery=true
    )
    List<Book> findBooksPublishedIn(@Param("year") Integer year);

    
}

