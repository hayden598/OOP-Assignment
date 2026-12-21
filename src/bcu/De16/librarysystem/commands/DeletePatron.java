package bcu.De16.librarysystem.commands;

import bcu.De16.librarysystem.main.LibraryException;
import bcu.De16.librarysystem.model.Library;
import bcu.De16.librarysystem.model.Patron;
import java.time.LocalDate;

public class DeletePatron implements Command {
	private final int patronId;
	public DeletePatron(int patronId) {
		this.patronId = patronId;
	}
	
	@Override
	public void execute(Library library, LocalDate currentDate) throws LibraryException {
		Patron patron = library.getPatronByID(patronId);
		if (patron.isDeleted()) {
			throw new LibraryException("Patron is already deleted");
		}
		if (patron.getBooks().isEmpty()) {
			throw new LibraryException("A patron that has book on loan can't be deleted");
		}
		patron.setDeleted(true);
		System.out.println("Patron " + patronId + " has been deleted");
	}

}
