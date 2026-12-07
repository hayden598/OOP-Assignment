package bcu.De16.librarysystem.data;

import bcu.De16.librarysystem.main.LibraryException;
import bcu.De16.librarysystem.model.Library;
import bcu.De16.librarysystem.model.Book;
import bcu.De16.librarysystem.model.Loan;
import bcu.De16.librarysystem.model.Patron;

import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDate;
import java.io.File;
import java.io.FileWriter;
import java.util.Scanner;

public class LoanDataManager implements DataManager {
    
    public final String RESOURCE = "./resources/data/loans.txt";

    @Override
    public void loadData(Library library) throws IOException, LibraryException {
        // TODO: implementation here
    	try (Scanner sc = new Scanner(new File(RESOURCE))) {
    		while (sc.hasNextLine()) {
    			String[] properties = sc.nextLine().split(SEPARATOR, -1);
    			int patronID = Integer.parseInt(properties[0]);
    			int bookID = Integer.parseInt(properties[1]);
    			LocalDate startDate = LocalDate.parse(properties[2]);
    			LocalDate dueDate = LocalDate.parse(properties[3]);
    			Patron patron = library.getPatronByID(patronID);
    			Book book = library.getBookByID(bookID);
    			Loan loan = new Loan(patron, book, startDate, dueDate);
    			book.setLoan(loan);
    			patron.addBook(book);
    		}
    	}
    }

    @Override
    public void storeData(Library library) throws IOException {
        // TODO: implementation here
    	try (PrintWriter out = new PrintWriter(new FileWriter(RESOURCE))) {
    		for (Book book : library.getBooks()) {
    			if (book.getLoan() != null) {
    				Loan loan = book.getLoan();
    				out.print(loan.getPatron().getId() + SEPARATOR);
    				out.print(book.getId() + SEPARATOR);
    				out.print(loan.getStartDate() + SEPARATOR);
    				out.println(loan.getDueDate());
    			}
    		}
    	}
    }
    
}
 