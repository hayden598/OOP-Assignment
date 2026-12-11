package bcu.De16.librarysystem.model;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;

import org.junit.jupiter.api.Test;

import bcu.De16.librarysystem.main.LibraryException;


class BookTest {

	@Test
	void testGetPublisher() {
		Book book = new Book(1, "Programming", "John Doe", "2026", "BCU");
		assertEquals("BCU", book.getPublisher());
	}
	
	@Test
	void testSetPublisher() {
		Book book = new Book(1, "Programming", "John Doe", "2026", "BCU");
		book.setPublisher("UCB");
		assertEquals("UCB", book.getPublisher());
	}
	
	@Test
	void testGetDetailsLong() {
		Book book = new Book(1, "Programming", "John Doe", "2026", "BCU");
		assertTrue(book.getDetailsLong().contains("BCU"));
	}
	
	@Test
	void testBookAvailable() {
		Book book = new Book(1, "Programming", "John Doe", "2026", "BCU");
		assertFalse(book.isOnLoan());
		assertEquals("Available", book.getStatus());
	}
	
	@Test
	void testSetLoan() {
		Book book = new Book(1, "Programming", "John Doe", "2026", "BCU");
		Patron patron = new Patron(1, "Bob Smith", "07123456789", "bob@gmail.com");
		Loan loan = new Loan(patron, book, LocalDate.now(), LocalDate.of(2026, 12, 11));
		book.setLoan(loan);
		assertTrue(book.isOnLoan());
		assertEquals("On loan", book.getStatus());
		assertEquals(loan, book.getLoan());
	}
	
	@Test
	void testSetDueDate() throws LibraryException {
		Book book = new Book(1, "Programming", "John Doe", "2026", "BCU");
		Patron patron = new Patron(1, "Bob Smith", "07123456789", "bob@gmail.com");
		Loan loan = new Loan(patron, book, LocalDate.now(), LocalDate.of(2026, 12, 11));
		book.setLoan(loan);
		LocalDate newDueDate = LocalDate.of(2026, 12, 25);
		book.setDueDate(newDueDate);
		assertEquals(newDueDate, book.getDueDate());
	}
	
	@Test
	void testSetDueDateWhenBookNotOnLoan() {
		Book book = new Book(1, "Programming", "John Doe", "2026", "BCU");
		try {
			book.setDueDate(LocalDate.of(2026, 12, 11));
			fail("LibraryException Expected");
		} catch (LibraryException e) {
			assertEquals("Book is not currently on loan.", e.getMessage());
		}
	}
	
	@Test
	void testRetrunToLibrary() {
		Book book = new Book(1, "Programming", "John Doe", "2026", "BCU");
		Patron patron = new Patron(1, "Bob Smith", "07123456789", "bob@gmail.com");
		Loan loan = new Loan(patron, book, LocalDate.now(), LocalDate.of(2026, 12, 11));
		book.setLoan(loan);
		book.returnToLibrary();
		assertFalse(book.isOnLoan());
		assertEquals("Available", book.getStatus());
	}
}
