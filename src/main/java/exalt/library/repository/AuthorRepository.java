package exalt.library.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import exalt.library.entity.Author;

public interface AuthorRepository extends JpaRepository<Author, Long> {
    
}
