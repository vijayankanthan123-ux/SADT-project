package com.test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class BookModelTest {

    private Book book;

    @BeforeEach
    void setUp() {
        book = new Book(
                "Clean Code",
                "Robert Martin",
                "Tech",
                "9780132350884",
                2008
        );
    }

    // ========== CONSTRUCTOR TESTS ==========

    @Test
    void testConstructor() {
        assertEquals("Clean Code", book.getTitle());
        assertEquals("Robert Martin", book.getAuthor());
        assertEquals("Tech", book.getGenre());
        assertEquals("9780132350884", book.getIsbn());
        assertEquals(2008, book.getYear());
        assertTrue(book.isAvailable());
    }

    @Test
    void testDefaultAvailable() {
        assertTrue(book.isAvailable());
    }

    // ========== GETTER TESTS ==========

    @Test
    void testGetTitle() {
        assertEquals("Clean Code", book.getTitle());
    }

    @Test
    void testGetAuthor() {
        assertEquals("Robert Martin", book.getAuthor());
    }

    @Test
    void testGetGenre() {
        assertEquals("Tech", book.getGenre());
    }

    @Test
    void testGetIsbn() {
        assertEquals("9780132350884", book.getIsbn());
    }

    @Test
    void testGetYear() {
        assertEquals(2008, book.getYear());
    }

    @Test
    void testGetBorrower_DefaultNull() {
        assertNull(book.getBorrower());
    }

    @Test
    void testGetBorrowCount_DefaultZero() {
        assertEquals(0, book.getBorrowCount());
    }

    // ========== SETTER TESTS ==========

    @Test
    void testSetTitle() {
        book.setTitle("New Title");
        assertEquals("New Title", book.getTitle());
    }

    @Test
    void testSetAuthor() {
        book.setAuthor("New Author");
        assertEquals("New Author", book.getAuthor());
    }

    @Test
    void testSetGenre() {
        book.setGenre("New Genre");
        assertEquals("New Genre", book.getGenre());
    }

    @Test
    void testSetIsbn() {
        book.setIsbn("NEW123");
        assertEquals("NEW123", book.getIsbn());
    }

    @Test
    void testSetYear() {
        book.setYear(2024);
        assertEquals(2024, book.getYear());
    }

    @Test
    void testSetAvailableFalse() {
        book.setAvailable(false);
        assertFalse(book.isAvailable());
    }

    @Test
    void testSetAvailableTrue() {
        book.setAvailable(false);
        book.setAvailable(true);
        assertTrue(book.isAvailable());
    }

    // ========== ID TESTS ==========

    @Test
    void testBookId() {
        book.setId(99);
        assertEquals(99, book.getId());
    }

    @Test
    void testSetIdZero() {
        book.setId(0);
        assertEquals(0, book.getId());
    }

    @Test
    void testSetIdNegative() {
        book.setId(-1);
        assertEquals(-1, book.getId());
    }

    @Test
    void testSetIdLarge() {
        book.setId(9999);
        assertEquals(9999, book.getId());
    }

    // ========== BORROW & RETURN TESTS ==========

    @Test
    void testBorrowBook() {
        book.borrow();
        assertFalse(book.isAvailable());
    }

    @Test
    void testReturnBook() {
        book.borrow();
        book.returnBook();
        assertTrue(book.isAvailable());
    }

    @Test
    void testMultipleBorrowReturn() {
        book.borrow();
        book.returnBook();
        book.borrow();
        assertFalse(book.isAvailable());
    }

    @Test
    void testMultipleBorrowReturnCycle() {
        for (int i = 0; i < 5; i++) {
            book.borrow();
            book.returnBook();
        }
        assertTrue(book.isAvailable());
    }

    // ========== BORROW COUNT TESTS ==========

    @Test
    void testBorrowCount_Increments() {
        book.borrow();
        assertEquals(1, book.getBorrowCount());
    }

    @Test
    void testBorrowCount_Multiple() {
        book.borrow();
        book.returnBook();
        book.borrow();
        assertEquals(2, book.getBorrowCount());
    }

    @Test
    void testBorrowCount_AfterReturn() {
        book.borrow();
        book.returnBook();
        assertEquals(1, book.getBorrowCount());
    }

    // ========== BORROWER TESTS ==========

    @Test
    void testBorrowWithName() {
        book.borrow("Alice");
        assertEquals("Alice", book.getBorrower());
        assertFalse(book.isAvailable());
    }

    @Test
    void testBorrowWithEmptyName() {
        book.borrow("");
        assertNotNull(book.getBorrower());
    }

    @Test
    void testGetBorrowerAfterBorrow() {
        book.borrow("John");
        assertEquals("John", book.getBorrower());
    }

    @Test
    void testBorrowerNullAfterReturn() {
        book.borrow("John");
        book.returnBook();
        assertNull(book.getBorrower());
    }

    // ========== YEAR VALIDATION TESTS ==========

    @Test
    void testYear1000_Valid() {
        Book b = new Book("A", "B", "C", "1", 1000);
        assertEquals(1000, b.getYear());
    }

    @Test
    void testYear2025_Valid() {
        Book b = new Book("A", "B", "C", "2", 2025);
        assertEquals(2025, b.getYear());
    }

    @Test
    void testYear2100_Valid() {
        Book b = new Book("A", "B", "C", "3", 2100);
        assertEquals(2100, b.getYear());
    }

    @Test
    void testYear999_Invalid() {

        IllegalArgumentException ex =
                assertThrows(IllegalArgumentException.class,
                        () -> new Book("A", "B", "C", "4", 999));

        assertNotNull(ex);
    }

    @Test
    void testYear2101_Invalid() {

        IllegalArgumentException ex =
                assertThrows(IllegalArgumentException.class,
                        () -> new Book("A", "B", "C", "5", 2101));

        assertNotNull(ex);
    }

    // ========== EMPTY FIELD TESTS ==========

    @Test
    void testEmptyTitle_Invalid() {

        IllegalArgumentException ex =
                assertThrows(IllegalArgumentException.class,
                        () -> new Book("", "B", "C", "6", 2020));

        assertNotNull(ex);
    }

    @Test
    void testEmptyAuthor_Invalid() {

        IllegalArgumentException ex =
                assertThrows(IllegalArgumentException.class,
                        () -> new Book("A", "", "C", "7", 2020));

        assertNotNull(ex);
    }

    @Test
    void testEmptyIsbn_Invalid() {

        IllegalArgumentException ex =
                assertThrows(IllegalArgumentException.class,
                        () -> new Book("A", "B", "C", "", 2020));

        assertNotNull(ex);
    }

    // ========== NULL FIELD TESTS ==========

    @Test
    void testNullTitle_Invalid() {

        IllegalArgumentException ex =
                assertThrows(IllegalArgumentException.class,
                        () -> new Book(null, "B", "C", "8", 2020));

        assertNotNull(ex);
    }

    @Test
    void testNullAuthor_Invalid() {

        IllegalArgumentException ex =
                assertThrows(IllegalArgumentException.class,
                        () -> new Book("A", null, "C", "9", 2020));

        assertNotNull(ex);
    }

    @Test
    void testNullGenre_Invalid() {

        IllegalArgumentException ex =
                assertThrows(IllegalArgumentException.class,
                        () -> new Book("A", "B", null, "10", 2020));

        assertNotNull(ex);
    }

    @Test
    void testNullIsbn_Invalid() {

        IllegalArgumentException ex =
                assertThrows(IllegalArgumentException.class,
                        () -> new Book("A", "B", "C", null, 2020));

        assertNotNull(ex);
    }

    // ========== EXCEPTION TESTS ==========

    @Test
    void testBorrowAlreadyBorrowed_ThrowsException() {

        book.borrow();

        IllegalStateException ex =
                assertThrows(IllegalStateException.class,
                        () -> book.borrow());

        assertNotNull(ex);
    }

    @Test
    void testReturnNotBorrowed_ThrowsException() {

        IllegalStateException ex =
                assertThrows(IllegalStateException.class,
                        () -> book.returnBook());

        assertNotNull(ex);
    }

    // ========== SPECIAL CHARACTER TESTS ==========

    @Test
    void testTitleWithNumbers() {
        Book b = new Book("Book 2024", "B", "C", "T1", 2020);
        assertEquals("Book 2024", b.getTitle());
    }

    @Test
    void testTitleWithSpecialChars() {
        Book b = new Book("Java & Python!", "B", "C", "T2", 2020);
        assertEquals("Java & Python!", b.getTitle());
    }

    @Test
    void testGenreWithSpaces() {
        Book b = new Book("A", "B", "Computer Science", "G1", 2020);
        assertEquals("Computer Science", b.getGenre());
    }

    @Test
    void testGenreWithSpecialChars() {
        Book b = new Book("A", "B", "Sci-Fi & Fantasy", "G2", 2020);
        assertEquals("Sci-Fi & Fantasy", b.getGenre());
    }

    @Test
    void testIsbnWithDashes() {
        Book b = new Book("A", "B", "C", "978-0-13-235088-4", 2020);
        assertEquals("978-0-13-235088-4", b.getIsbn());
    }

    // ========== TRIM TESTS ==========

    @Test
    void testTitleTrimmed() {
        Book b = new Book("  Title  ", "Author", "Genre", "TRIM1", 2020);
        assertEquals("Title", b.getTitle());
    }

    @Test
    void testAuthorTrimmed() {
        Book b = new Book("Title", "  Author  ", "Genre", "TRIM2", 2020);
        assertEquals("Author", b.getAuthor());
    }

    @Test
    void testGenreTrimmed() {
        Book b = new Book("Title", "Author", "  Genre  ", "TRIM3", 2020);
        assertEquals("Genre", b.getGenre());
    }

    @Test
    void testIsbnTrimmed() {
        Book b = new Book("Title", "Author", "Genre", "  ISBN123  ", 2020);
        assertEquals("ISBN123", b.getIsbn());
    }

    // ========== EQUALS & HASHCODE TESTS ==========

    @Test
    void testEquals_SameObject() {
        assertEquals(book, book);
    }

    @Test
    void testEquals() {
        Book b1 = new Book("Title", "Author", "Genre", "ISBN123", 2020);
        Book b2 = new Book("Title", "Author", "Genre", "ISBN123", 2020);
        assertEquals(b1, b2);
    }

    @Test
    void testEquals_DifferentIsbn() {
        Book b1 = new Book("Title", "Author", "Genre", "ISBN1", 2020);
        Book b2 = new Book("Title", "Author", "Genre", "ISBN2", 2020);
        assertNotEquals(b1, b2);
    }

    @Test
    void testEquals_Null() {
        assertNotEquals(book, null);
    }

    @Test
    void testEquals_DifferentClass() {
        assertNotEquals(book, "String");
    }

    @Test
    void testHashCode_SameIsbn() {
        Book b1 = new Book("A", "B", "C", "CODE123", 2020);
        Book b2 = new Book("D", "E", "F", "CODE123", 2021);

        assertEquals(b1.hashCode(), b2.hashCode());
    }

    @Test
    void testHashCode_DifferentIsbn() {
        Book b1 = new Book("A", "B", "C", "111", 2020);
        Book b2 = new Book("A", "B", "C", "222", 2020);

        assertNotEquals(b1.hashCode(), b2.hashCode());
    }

    // ========== TO STRING TESTS ==========

    @Test
    void testToString() {
        String str = book.toString();
        assertTrue(str.contains("Clean Code"));
    }

    // ========== INTEGRATION TEST ==========

    @Test
    void testAddBorrowReturnFlow() {

        Book b = new Book("Flow", "Author", "Genre", "FLOW1", 2020);

        assertTrue(b.isAvailable());

        b.borrow();
        assertFalse(b.isAvailable());

        b.returnBook();
        assertTrue(b.isAvailable());
    }
}