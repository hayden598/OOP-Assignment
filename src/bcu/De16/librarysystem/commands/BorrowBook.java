package bcu.De16.librarysystem.commands;

import bcu.De16.librarysystem.main.LibraryException;
import bcu.De16.librarysystem.model.Book;
import bcu.De16.librarysystem.model.Library;
import bcu.De16.librarysystem.model.Loan;
import bcu.De16.librarysystem.model.Patron;

import java.time.LocalDate;

public class BorrowBook implements Command {
	
	private static final int MAX_BOOKS_ON_LOAN = 2;

    private final int patronId;
    private final int bookId;

    public BorrowBook(int patronId, int bookId) {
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

        if (book.getLoan() != null) {
            throw new LibraryException("Book #" + book.getId() + " is already on loan.");
        }
        if (patron.isDeleted()) {
            throw new LibraryException("Patron #" + patron.getId() + " has been deleted.");
        }
        if (book.isDeleted()) {
            throw new LibraryException("Book #" + book.getId() + " has been deleted.");
        }
        
        int activeLoans = countActiveLoans(patron);
        if (activeLoans >= MAX_BOOKS_ON_LOAN) {
            throw new LibraryException("Patron #" + patron.getId()
                    + " has reached the maximum limit of " + MAX_BOOKS_ON_LOAN + " books on loan.");
        }

        LocalDate startDate = currentDate;
        LocalDate dueDate = currentDate.plusDays(library.getLoanPeriod());
        Loan loan = new Loan(patron, book, startDate, dueDate);

        book.setLoan(loan);
        patron.borrowBook(book, dueDate);

        System.out.println("Book #" + book.getId() + " (" + book.getTitle() + ") issued to Patron #"
                + patron.getId() + " (" + patron.getName() + "), due " + dueDate + ".");
    }
    
    private int countActiveLoans(Patron patron) {
        int count = 0;
        for (Book borrowed : patron.getBooks()) {
            if (!borrowed.isDeleted()) {
                count++;
            }
        }
        return count;
    }
}
