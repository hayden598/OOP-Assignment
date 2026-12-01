package bcu.De16.librarysystem.data;

import bcu.De16.librarysystem.main.LibraryException;
import bcu.De16.librarysystem.model.Library;

import java.io.IOException;

public class PatronDataManager implements DataManager {

    private final String RESOURCE = "./resources/data/patrons.txt";
    
    @Override
    public void loadData(Library library) throws IOException, LibraryException {
        // TODO: implementation here
    }

    @Override
    public void storeData(Library library) throws IOException {
        // TODO: implementation here
    }
}
 