package bcu.De16.librarysystem.data;

import bcu.De16.librarysystem.commands.Command;
import bcu.De16.librarysystem.main.LibraryException;
import bcu.De16.librarysystem.model.Book;
import bcu.De16.librarysystem.model.Library;
import bcu.De16.librarysystem.model.Loan;
import bcu.De16.librarysystem.model.Patron;

import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class StorageManager {

    private StorageManager() {
    }

    public static void executeAndPersist(Library library, Command command, LocalDate currentDate)
            throws LibraryException {
        Snapshot snapshot = Snapshot.capture(library);
        command.execute(library, currentDate);

        try {
            LibraryData.store(library);
        } catch (IOException ex) {
            snapshot.restore(library);
            throw new LibraryException(
                    "Failed to save changes to storage (" + ex.getMessage()
                            + "). Changes have been rolled back."
            );
        }
    }

    private static final class Snapshot {
        private final List<Book> booksList;
        private final Map<Integer, Book> booksById;
        private final Map<Integer, Patron> patronsById;
        private final Map<Integer, Loan> bookLoans;
        private final Map<Loan, LocalDate> loanDueDates;
        private final Map<Integer, List<Book>> patronBooks;

        private Snapshot(
                List<Book> booksList,
                Map<Integer, Book> booksById,
                Map<Integer, Patron> patronsById,
                Map<Integer, Loan> bookLoans,
                Map<Loan, LocalDate> loanDueDates,
                Map<Integer, List<Book>> patronBooks) {
            this.booksList = booksList;
            this.booksById = booksById;
            this.patronsById = patronsById;
            this.bookLoans = bookLoans;
            this.loanDueDates = loanDueDates;
            this.patronBooks = patronBooks;
        }

        static Snapshot capture(Library library) {
            List<Book> booksCopy = new ArrayList<>(library.getBooks());
            Map<Integer, Book> booksMap = new LinkedHashMap<>();
            Map<Integer, Loan> loansMap = new LinkedHashMap<>();
            Map<Loan, LocalDate> dueDatesMap = new LinkedHashMap<>();

            for (Book book : booksCopy) {
                booksMap.put(book.getId(), book);
                Loan loan = book.getLoan();
                loansMap.put(book.getId(), loan);
                if (loan != null) {
                    dueDatesMap.put(loan, loan.getDueDate());
                }
            }

            Map<Integer, Patron> patronsMap = new LinkedHashMap<>();
            Map<Integer, List<Book>> patronBooksMap = new LinkedHashMap<>();
            for (Patron patron : library.getPatrons().values()) {
                patronsMap.put(patron.getId(), patron);
                patronBooksMap.put(patron.getId(), new ArrayList<>(patron.getBooks()));
            }

            return new Snapshot(booksCopy, booksMap, patronsMap, loansMap, dueDatesMap, patronBooksMap);
        }

        void restore(Library library) {
            List<Book> currentBooks = library.getBooks();
            currentBooks.clear();
            currentBooks.addAll(booksList);

            for (Book book : booksList) {
                Loan originalLoan = bookLoans.get(book.getId());
                book.setLoan(originalLoan);
                if (originalLoan != null && loanDueDates.containsKey(originalLoan)) {
                    originalLoan.setDueDate(loanDueDates.get(originalLoan));
                }
            }

            Map<Integer, Patron> currentPatrons = library.getPatrons();
            currentPatrons.clear();
            currentPatrons.putAll(patronsById);

            for (Patron patron : patronsById.values()) {
                List<Book> borrowed = patron.getBooks();
                borrowed.clear();
                List<Book> savedBooks = patronBooks.get(patron.getId());
                if (savedBooks != null) {
                    for (Book b : savedBooks) {
                        if (booksById.containsKey(b.getId())) {
                            borrowed.add(b);
                        }
                    }
                }
            }
        }
    }
}
