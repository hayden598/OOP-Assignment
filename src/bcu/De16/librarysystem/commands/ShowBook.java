package bcu.De16.librarysystem.commands;

import bcu.De16.librarysystem.main.LibraryException;
import bcu.De16.librarysystem.model.Library;
import bcu.De16.librarysystem.model.Book;
import java.time.LocalDate;

public class ShowBook implements Command {
	private final int id;
	public ShowBook(int id) {
		this.id = id;// This saves the book ID that is entered by the user 
	}
	
	@Override
	public void execute(Library library, LocalDate currentDate) throws LibraryException {
		Book book = library.getBookByID(id);// This uses the ID of the book to find the book
		System.out.println(book.getDetailsLong());// This uses the method from book to show all the details of the chosen book
	}

}
