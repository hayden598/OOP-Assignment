package bcu.De16.librarysystem.commands;

import bcu.De16.librarysystem.main.LibraryException;
import bcu.De16.librarysystem.model.Library;

import java.time.LocalDate;

public class AddPatron implements Command {

    private final String name;
    private final String phone;

    public AddPatron(String name, String phone) {
        this.name = name;
        this.phone = phone;
    }

    @Override
    public void execute(Library library, LocalDate currentDate) throws LibraryException {
        // TODO: implementation here
        if (name == null || name.isBlank()) {
            throw new LibraryException("Patron name cannot be blank.");
        }
        if (phone == null || phone.isBlank()) {
            throw new LibraryException("Patron phone number cannot be blank.");
        }

        int nextId = getNextPatronId(library);
        Patron patron = new Patron(nextId, name.trim(), phone.trim());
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
 
