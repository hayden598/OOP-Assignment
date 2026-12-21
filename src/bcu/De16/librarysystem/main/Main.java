package bcu.De16.librarysystem.main;

import bcu.De16.librarysystem.commands.Command;
import bcu.De16.librarysystem.data.LibraryData;
import bcu.De16.librarysystem.model.Library;
import bcu.De16.librarysystem.data.StorageManager;

import java.io.*;
import java.time.LocalDate;

public class Main {

    public static void main(String[] args) throws IOException, LibraryException {
        
        Library library = LibraryData.load();

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        System.out.println("Library system");
        System.out.println("Enter 'help' to see a list of available commands.");
        while (true) {
            System.out.print("> ");
            String line = br.readLine();
            if (line.equals("exit")) {
                break;
            }

            try {
                Command command = CommandParser.parse(line);
                if (isMutatingCommand(line)) {
                    StorageManager.executeAndPersist(library, command, LocalDate.now());
                } else {
                    command.execute(library, LocalDate.now());
                }
            } catch (LibraryException ex) {
                System.out.println(ex.getMessage());
            }
        }
        try {
            LibraryData.store(library);
        } catch (IOException ioEx) {
            System.out.println("Error: Failed to save data on exit (" + ioEx.getMessage() + ").");
        }
        System.exit(0);
    }
    
    private static boolean isMutatingCommand(String line) {
        String cmd = line.trim().split("\\s+", 2)[0].toLowerCase();
        switch (cmd) {
            case "addbook":
            case "addpatron":
            case "borrow":
            case "renew":
            case "return":
            case "deletebook":
            case "deletepatron":
                return true;
            default:
                return false;
        }
    }
}
 