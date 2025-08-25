package exalt.library.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import exalt.library.entity.Publisher;

public interface PublisherRepository extends JpaRepository<Publisher, Long> {
    
}
