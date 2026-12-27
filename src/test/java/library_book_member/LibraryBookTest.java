package library_book_member;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertSame;

public class LibraryBookTest {
    private Member kelly;
    private Member alex;
    private LibraryBook abc;

    @BeforeEach
    void setUp() {
        abc = new LibraryBook("Hunger Games");
        kelly = new Member("Kelly");
        alex = new Member("Alex");
    }

    @Test
    void newBookIsAvailable() {
        assertTrue(abc.isAvailable());
        assertNull(abc.borrower());
        assertEquals("Hunger Games", abc.bookTitle());
    }

    @Test
    void borrowSucceeds() {
        assertTrue(kelly.borrowBook(abc));
        assertFalse(abc.isAvailable());
        assertSame(kelly, abc.borrower());
        assertEquals("Kelly", abc.borrower().getName());
    }

    @Test
    void borrowFails() {
        assertTrue(kelly.borrowBook(abc));
        assertFalse(alex.borrowBook(abc));
        assertSame(kelly, abc.borrower());
        assertFalse(abc.isAvailable());
    }

    @Test
    void returnFails() {
        assertTrue(kelly.borrowBook(abc));
        assertFalse(alex.returnBook(abc));
        assertSame(kelly, abc.borrower());
        assertFalse(abc.isAvailable());
    }

    @Test
    void returnSucceeds() {
        assertTrue(kelly.borrowBook(abc));
        assertTrue(kelly.returnBook(abc));
        assertNull(abc.borrower());
        assertTrue(abc.isAvailable());
    }
}
