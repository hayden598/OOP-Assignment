package bcu.De16.librarysystem.commands;

import bcu.De16.librarysystem.main.LibraryException;
import bcu.De16.librarysystem.model.Library;
import bcu.De16.librarysystem.model.Book;
import java.time.LocalDate;

public class ShowBook implements Command {
	private final int id;
	public ShowBook(int id) {
		this.id = id;
	}
	
	@Override
	public void execute(Library library, LocalDate currentDate) throws LibraryException {
		Book book = library.getBookByID(id);
		System.out.println(book.getDetailsLong());
	}

}
