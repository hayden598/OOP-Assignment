package bcu.De16.librarysystem.commands;

import bcu.De16.librarysystem.main.LibraryException;
import bcu.De16.librarysystem.model.Book;
import bcu.De16.librarysystem.model.Library;
import java.time.LocalDate;

public class DeleteBook implements Command {
	private final int bookId;
	public DeleteBook(int bookId) {
		this.bookId = bookId;
	}
	
	@Override
	public void execute(Library library, LocalDate currentDate) throws LibraryException {
		Book book = library.getBookByID(bookId);
		if (book.isDeleted()) {
			throw new LibraryException("Book is already deleted");
		}
		if (book.isOnLoan()) {
			throw new LibraryException("A book that is on loan can't be deleted");
		}
		book.setDeleted(true);
		System.out.println("Book " + bookId + " has been deleted");
	}
	
}
