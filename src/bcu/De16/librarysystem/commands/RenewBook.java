package bcu.De16.librarysystem.commands;

import bcu.De16.librarysystem.main.LibraryException;
import bcu.De16.librarysystem.model.Book;
import bcu.De16.librarysystem.model.Library;
import bcu.De16.librarysystem.model.Loan;
import bcu.De16.librarysystem.model.Patron;

import java.time.LocalDate;

public class RenewBook implements Command {

    private final int patronId;
    private final int bookId;

    public RenewBook(int patronId, int bookId) {
        this.patronId = patronId;
        this.bookId = bookId;
    }

    @Override
    public void execute(Library library, LocalDate currentDate) throws LibraryException {
        if (currentDate == null) {
            throw new LibraryException("Current date cannot be null.");
        }

        Patron patron = library.getPatronByID(patronId);
        Book book = library.getBookByID(bookId);

        Loan loan = book.getLoan();
        if (loan == null) {
            throw new LibraryException("Book #" + book.getId() + " is not currently on loan.");
        }
        if (loan.getPatron() != null && loan.getPatron().getId() != patron.getId()) {
            throw new LibraryException("Book #" + book.getId() + " is not on loan to Patron #" + patron.getId() + ".");
        }

        LocalDate newDueDate = currentDate.plusDays(library.getLoanPeriod());
        book.setDueDate(newDueDate);
        patron.renewBook(book, newDueDate);

        System.out.println("Book #" + book.getId() + " (" + book.getTitle() + ") renewed for Patron #"
                + patron.getId() + " (" + patron.getName() + "), new due date: " + newDueDate + ".");
    }
}
