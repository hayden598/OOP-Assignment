package bcu.De16.librarysystem.commands;

import bcu.De16.librarysystem.main.LibraryException;
import bcu.De16.librarysystem.model.Library;
import bcu.De16.librarysystem.model.Patron;
import bcu.De16.librarysystem.model.Book;
import java.time.LocalDate;

public class ListPatrons implements Command {
	@Override
	public void execute(Library library, LocalDate currentDate) throws LibraryException {
		if (library.getPatrons().isEmpty()) {
			System.out.println("No patrons have been registered");
			return;
		}
		for (Patron patron : library.getPatrons().values()) {
			if (!patron.isDeleted()) { 
				System.out.println("Patron ID " + patron.getId());
				System.out.println("Name " + patron.getName());
				System.out.println("Phone " + patron.getPhone());
				System.out.println("Email " + patron.getEmail());
				System.out.print("Borrowed books ");
				if (patron.getBooks().isEmpty()) {
					System.out.println("none");
				} else {
					for (Book book : patron.getBooks()) {
						System.out.print(book.getTitle());
					}
					System.out.println();
				}
			}
		}
	}
}
