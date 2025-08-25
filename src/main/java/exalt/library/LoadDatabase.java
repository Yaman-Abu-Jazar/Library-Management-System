package exalt.library;

// import org.slf4j.Logger;
// import org.slf4j.LoggerFactory;
// import org.springframework.boot.CommandLineRunner;
// import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

// import exalt.library.entity.Author;
// import exalt.library.entity.Book;
// import exalt.library.entity.Publisher;
// import exalt.library.repository.AuthorRepository;
// import exalt.library.repository.BookRepository;
// import exalt.library.repository.PublisherRepository;

@Configuration
class LoadDatabase {

    // private static final Logger log = LoggerFactory.getLogger(LoadDatabase.class);

    // @Bean
    // CommandLineRunner initDatabase(AuthorRepository authorRepository, BookRepository bookRepository, PublisherRepository publisherRepository) {

    //     return args -> {
    //         // --- Authors ---
    //         authorRepository.save(new Author("J.K. Rowling", "UK"));
    //         authorRepository.save(new Author("George R.R. Martin", "USA"));
    //         authorRepository.save(new Author("Haruki Murakami", "Japan"));
    //         authorRepository.save(new Author("Agatha Christie", "UK"));

    //         authorRepository.findAll().forEach(author -> 
    //             log.info("Preloaded Author: " + author)
    //         );

    //         // --- Publishers ---
    //         publisherRepository.save(new Publisher("Bloomsbury", "London, UK"));
    //         publisherRepository.save(new Publisher("Bantam Books", "New York, USA"));
    //         publisherRepository.save(new Publisher("Shinchosha", "Tokyo, Japan"));
    //         publisherRepository.save(new Publisher("HarperCollins", "London, UK"));

    //         publisherRepository.findAll().forEach(publisher -> 
    //             log.info("Preloaded Publisher: " + publisher)
    //         );

    //         // --- Books ---
    //         // Fetch authors and publishers first (assuming IDs start from 1)
    //         Author rowling = authorRepository.findById(1L).get();
    //         Author martin = authorRepository.findById(2L).get();
    //         Author murakami = authorRepository.findById(3L).get();
    //         Author christie = authorRepository.findById(4L).get();

    //         Publisher bloomsbury = publisherRepository.findById(1L).get();
    //         Publisher bantam = publisherRepository.findById(2L).get();
    //         Publisher shinchosha = publisherRepository.findById(3L).get();
    //         Publisher harper = publisherRepository.findById(4L).get();

    //         bookRepository.save(new Book("Harry Potter and the Sorcerer's Stone", 1997, rowling, bloomsbury));
    //         bookRepository.save(new Book("Harry Potter and the Chamber of Secrets", 1998, rowling, bloomsbury));
    //         bookRepository.save(new Book("A Game of Thrones", 1996, martin, bantam));
    //         bookRepository.save(new Book("A Clash of Kings", 1998, martin, bantam));
    //         bookRepository.save(new Book("Norwegian Wood", 1987, murakami, shinchosha));
    //         bookRepository.save(new Book("Kafka on the Shore", 2002, murakami, shinchosha));
    //         bookRepository.save(new Book("Murder on the Orient Express", 1934, christie, harper));
    //         bookRepository.save(new Book("And Then There Were None", 1939, christie, harper));

    //         bookRepository.findAll().forEach(book -> 
    //             log.info("Preloaded Book: " + book)
    //         );
    //     };

    // }
}
