package bcu.De16.librarysystem.commands;

import bcu.De16.librarysystem.main.LibraryException;
import bcu.De16.librarysystem.model.Book;
import bcu.De16.librarysystem.model.Library;
import bcu.De16.librarysystem.model.Patron;

import java.time.LocalDate;
import java.util.List;

public class ShowPatron implements Command {

    private final int id;

    public ShowPatron(int id) {
        this.id = id;
    }

    @Override
    public void execute(Library library, LocalDate currentDate) throws LibraryException {
        Patron patron = library.getPatronByID(id);
        List<Book> books = patron.getBooks();

        System.out.println("Patron #" + patron.getId());
        System.out.println("Name: " + patron.getName());
        System.out.println("Phone: " + patron.getPhone());
        System.out.println("Email: " + patron.getEmail());
        System.out.println("Borrowed books (" + books.size() + "):");

        if (books.isEmpty()) {
            System.out.println("  None");
        } else {
            for (Book book : books) {
                System.out.println("  - #" + book.getId() + ": " + book.getTitle());
            }
        }
    }
}
