package bcu.De16.librarysystem.data;

import bcu.De16.librarysystem.main.LibraryException;
import bcu.De16.librarysystem.model.Library;

import java.io.IOException;

public interface DataManager {
    
    public static final String SEPARATOR = "::";
    
    public void loadData(Library library) throws IOException, LibraryException;
    public void storeData(Library library) throws IOException;
}
 