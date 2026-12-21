package bcu.De16.librarysystem.data;

import bcu.De16.librarysystem.main.LibraryException;
import bcu.De16.librarysystem.model.Library;
import bcu.De16.librarysystem.model.Patron;

import java.io.IOException;
import java.util.Scanner;
import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;

public class PatronDataManager implements DataManager {

    private final String RESOURCE = "./resources/data/patrons.txt";
    
    @Override
    public void loadData(Library library) throws IOException, LibraryException {
        // TODO: implementation here
    	try (Scanner sc = new Scanner(new File(RESOURCE))) {
    		while (sc.hasNextLine()) {
    			String[] properties = sc.nextLine().split(SEPARATOR, -1);
    			int id = Integer.parseInt(properties[0]);
    			String name = properties[1];
    			String phone = properties[2];
    			String email = properties.length > 3 ? properties[3] : "";
    			boolean deleted = properties.length > 4 && Boolean.parseBoolean(properties[4]);
    			Patron patron = new Patron(id, name, phone, email);
    			patron.setDeleted(deleted);
    			library.addPatron(patron);
    		}
    	}
    }

    @Override
    public void storeData(Library library) throws IOException {
        // TODO: implementation here
    	try (PrintWriter out = new PrintWriter(new FileWriter(RESOURCE))) {
    		for (Patron patron : library.getPatrons().values()) {
    			out.print(patron.getId() + SEPARATOR);
    			out.print(patron.getName() + SEPARATOR);
    			out.print(patron.getPhone() + SEPARATOR);
    			out.print(patron.getEmail() + SEPARATOR);
    			out.println(patron.isDeleted());
    		}
    	}
    }
}
 