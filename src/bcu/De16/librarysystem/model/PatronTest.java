package bcu.De16.librarysystem.model;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;

import org.junit.jupiter.api.Test;

import bcu.De16.librarysystem.main.LibraryException;

class PatronTest {

	@Test
	void testGetEmail() {
		Patron patron = new Patron(1, "John Doe", "07123456789", "john@gmail.com");
		assertEquals("john@gmail.com", patron.getEmail());
	}
	
	@Test
	void testSetEmail() {
		Patron patron = new Patron(1, "John Doe", "07123456789", "john@gmail.com");
		patron.setEmail("Doe@gmail.com");
		assertEquals("Doe@gmail.com", patron.getEmail());
	}
	
	@Test
	void testBorrowBook() throws LibraryException {
		Patron patron = new Patron(1, "John Doe", "07123456789", "john@gmail.com");
		Book book = new Book(1, "Computing", "Bob Smith", "2026", "BCU");
		patron.borrowBook(book, LocalDate.of(2026, 12, 11));
		assertTrue(patron.getBooks().contains(book));
		assertTrue(book.isOnLoan());
	}
	
	@Test
	void testRenewBook() throws LibraryException {
		Patron patron = new Patron(1, "John Doe", "07123456789", "john@gmail.com");
		Book book = new Book(1, "Computing", "Bob Smith", "2026", "BCU");
		patron.borrowBook(book, LocalDate.of(2026, 12, 11));
		LocalDate newDueDate = LocalDate.of(2026, 12, 25);
		patron.renewBook(book, newDueDate);
		assertEquals(newDueDate, book.getDueDate());
	}
	
	@Test
	void testReturnBook() throws LibraryException {
		Patron patron = new Patron(1, "John Doe", "07123456789", "john@gmail.com");
		Book book = new Book(1, "Computing", "Bob Smith", "2026", "BCU");
		patron.borrowBook(book, LocalDate.of(2026, 12, 11));
		patron.returnBook(book);
		assertFalse(patron.getBooks().contains(book));
		assertFalse(book.isOnLoan());
	}
	
	@Test
	void testReturnBookNotBorrowed() {
		Patron patron = new Patron(1, "John Doe", "07123456789", "john@gmail.com");
		Book book = new Book(1, "Computing", "Bob Smith", "2026", "BCU");
		try {
			patron.returnBook(book);
			fail("LibraryException expected");
		} catch (LibraryException e) {
			assertEquals("This book has not been borrowed", e.getMessage());
		}
	}

}
