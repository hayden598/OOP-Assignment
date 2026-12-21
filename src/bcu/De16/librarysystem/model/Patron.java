package bcu.De16.librarysystem.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import bcu.De16.librarysystem.main.LibraryException;

public class Patron {
    
    private int id;
    private String name;
    private String phone;
    private String email;
    private final List<Book> books = new ArrayList<>();
    private boolean deleted = false;
    
    // TODO: implement constructor here
    public Patron(int id, String name, String phone, String email) {
    	this.id = id;
    	this.name = name;
    	this.phone = phone;
    	this.email = email;
    }
    
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }
    
    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public List<Book> getBooks() {
        return books;
    }
    
    public boolean isDeleted() {
    	return deleted;
    }
    
    public void setDeleted(boolean deleted) {
    	this.deleted = deleted;
    }
    
    public void borrowBook(Book book, LocalDate dueDate) throws LibraryException {
        // TODO: implementation here
        if (book == null) {
        	throw new LibraryException("Book cannot be null.");
        }
        if (book.isOnLoan()) {
        	throw new LibraryException("Book is already on loan");
        }
        Loan loan = new Loan(this, book, LocalDate.now(), dueDate);
        book.setLoan(loan);
        books.add(book);
    }

    public void renewBook(Book book, LocalDate dueDate) throws LibraryException {
        // TODO: implementation here
        if (book == null) {
        	throw new LibraryException("Book cannot be null.");
        }
        if (!books.contains(book)) {
        	throw new LibraryException("Patron does not have this book on loan.");
        }
        book.setDueDate(dueDate);
    }

    public void returnBook(Book book) throws LibraryException {
        // TODO: implementation here
    	if (!books.contains(book)) {
    		throw new LibraryException("This book has not been borrowed");
    	}
    	books.remove(book);
    	book.returnToLibrary();
    }
    
    public void addBook(Book book) {
        // TODO: implementation here
        if (book != null && !books.contains(book)) {
        books.add(book);
    }
    }
}
 
