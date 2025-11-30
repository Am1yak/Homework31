import org.junit.Before;
import org.junit.Test;
import org.junit.jupiter.api.BeforeEach;

import java.util.Arrays;
import java.util.List;

import static org.junit.Assert.*;

public class LibraryTest {
    private Library library;

    @Before
    public void setUp() {
        library = new Library();
    }

    @Test
    public void testAddBook() {
        Book book = new Book("1892");
        library.addBook(book);

        assertEquals(1, library.getBookCount());
        assertTrue(library.getBooks().contains(book));
    }

    @Test
    public void testRemoveBook() {
        Book book = new Book("1892");
        library.addBook(book);
        library.removeBook(book);

        assertEquals(0, library.getBookCount());
        assertFalse(library.getBooks().contains(book));
    }

    @Test
    public void testGetBooks() {
        Book book = new Book("1892");
        Book book2 = new Book("451");

        library.addBook(book);
        library.addBook(book2);

        List<Book> books = Arrays.asList(book, book2);
        assertEquals(books, library.getBooks());
    }
}
