package bcu.De16.librarysystem.commands;

import bcu.De16.librarysystem.gui.MainWindow;
import bcu.De16.librarysystem.main.LibraryException;
import bcu.De16.librarysystem.model.Library;

import java.time.LocalDate;

public class LoadGUI implements Command {

    @Override
    public void execute(Library library, LocalDate currentDate) throws LibraryException {
        new MainWindow(library);
    }
    
}
 