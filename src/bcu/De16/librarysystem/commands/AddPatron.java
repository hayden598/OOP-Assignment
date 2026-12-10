package bcu.De16.librarysystem.commands;//test

import bcu.De16.librarysystem.main.LibraryException;
import bcu.De16.librarysystem.model.Library;
import bcu.De16.librarysystem.model.Patron;

import java.time.LocalDate;

public class AddPatron implements Command {

    private final String name;
    private final String phone;
    private final String email;

    public AddPatron(String name, String phone, String email) {
        this.name = name;
        this.phone = phone;
        this.email = email;
    }
    
    public AddPatron(String name, String phone) {
        this(name, phone, "");
    }

    @Override
    public void execute(Library library, LocalDate currentDate) throws LibraryException {
        // TODO: implementation here
        if (name == null || name.trim().isEmpty()) {
            throw new LibraryException("Patron name cannot be blank.");
        }
        if (phone == null || phone.trim().isEmpty()) {
            throw new LibraryException("Patron phone number cannot be blank.");
        }
        

        String safeEmail = email == null ? "" : email.trim();
        int nextId = getNextPatronId(library);
        Patron patron = new Patron(nextId, name.trim(), phone.trim(), safeEmail);
        library.addPatron(patron);

        System.out.println("Patron #" + patron.getId() + " (" + patron.getName() + ") added.");
    }

    private int getNextPatronId(Library library) {
        int maxId = 0;
        for (Patron p : library.getPatrons().values()) {
            if (p.getId() > maxId) {
                maxId = p.getId();
            }
        }
        return maxId + 1;
    }
}
 
