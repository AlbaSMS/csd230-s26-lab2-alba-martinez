package csd230.s26.lab1.repositories;

import com.github.javafaker.Faker;
import csd230.s26.lab1.entities.BookEntity;
import csd230.s26.lab1.entities.LaptopEntity;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE) // Use real MySQL, not H2
@Transactional(propagation = Propagation.NOT_SUPPORTED) // Don't rollback so data persists for inspection
class ProductRepositoryTest {

    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private  LaptopRepository laptopRepository;

    private final Faker faker = new Faker();

    @Test
    void testSaveAndRetrieveBook() {

        // 1. Create a fake book
        BookEntity book = new BookEntity(
                faker.book().author(),
                faker.book().title(),
                29.99,
                10
        );

        // 2. Save to database
        bookRepository.save(book);
        Long savedId = book.getId();
        assertNotNull(savedId, "ID should be generated upon saving");

        // 3. Retrieve and Verify
        BookEntity foundBook = bookRepository.findById(savedId).orElseThrow();
        assertEquals(book.getTitle(), foundBook.getTitle());
        assertEquals(book.getAuthor(), foundBook.getAuthor());

        System.out.println("Successfully verified book: " + foundBook.getTitle());
    }

    // 1. CRUD Test
    @Test
    void testDeleteBook() {
        BookEntity book = new BookEntity(
                faker.book().author(),
                faker.book().title(),
                19.99,
                5
        );

        // Save
        bookRepository.save(book);
        Long id = book.getId();
        assertTrue(bookRepository.findById(id).isPresent());

        // Delete
        bookRepository.deleteById(id);

        // Verify
        assertFalse(bookRepository.findById(id).isPresent());
        IO.println("Book deleted successfully.");
    }

    // 2. Derived Query Test
    @Test
    void testFindByAuthor() {
        String author = "J.K. Rowling";

        BookEntity book1 = new BookEntity(
                author,
                "Harry Potter 1",
                25.99,
                8
        );

        BookEntity book2 = new BookEntity(
                author,
                "Harry Potter 2",
                27.99,
                6
        );

        bookRepository.save(book1);
        bookRepository.save(book2);

        // Run derived query
        List<BookEntity> books = bookRepository.findByAuthor(author);

        // Verify
        assertFalse(books.isEmpty());
        assertEquals(2, books.size());

        for (BookEntity book : books) {
            assertEquals(author, book.getAuthor());
        }

        IO.println("findByAuthor query works correctly.");
    }

    // 3. Niche Test
    @Test
    void testSaveAndRetrieved() {
        LaptopEntity laptop = new LaptopEntity(
                16.0,
                16,
                12,
                "Lenovo",
                1199.99
        );

        // Save
        laptopRepository.save(laptop);
        Long savedId = laptop.getId();
        assertNotNull(savedId);

        // Retrieve
        LaptopEntity foundLaptop = laptopRepository.findById(savedId).orElseThrow();

        // Verify
        assertEquals(laptop.getScreenSizeInches(), foundLaptop.getScreenSizeInches());
        assertEquals(laptop.getRamGB(), foundLaptop.getRamGB());
        assertEquals(laptop.getBrand(), foundLaptop.getBrand());

        IO.println("Successfully verified laptop.");
    }
}