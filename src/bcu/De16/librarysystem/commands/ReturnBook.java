package bcu.De16.librarysystem.commands;

import bcu.De16.librarysystem.main.LibraryException;
import bcu.De16.librarysystem.model.Book;
import bcu.De16.librarysystem.model.Library;
import bcu.De16.librarysystem.model.Patron;
import java.time.LocalDate;

public class ReturnBook implements Command {
	private final int patronID;
	private final int bookID;
	public ReturnBook(int patronID, int bookID) {
		this.patronID = patronID;
		this.bookID = bookID;
	}
	
	@Override
	public void execute(Library library, LocalDate currentDate) throws LibraryException {
		Patron patron = library.getPatronByID(patronID);
		Book book = library.getBookByID(bookID);
		patron.returnBook(book);
		System.out.println("Book " + bookID + " was returned");
	}
}
