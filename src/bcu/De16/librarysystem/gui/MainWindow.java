package bcu.De16.librarysystem.gui;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.UIManager;

import bcu.De16.librarysystem.data.LibraryData;
import bcu.De16.librarysystem.main.LibraryException;
import bcu.De16.librarysystem.model.Book;
import bcu.De16.librarysystem.model.Library;
import bcu.De16.librarysystem.model.Patron;

public class MainWindow extends JFrame implements ActionListener {

    private JMenuBar menuBar;
    private JMenu adminMenu;
    private JMenu booksMenu;
    private JMenu membersMenu;

    private JMenuItem adminExit;

    private JMenuItem booksView;
    private JMenuItem booksAdd;
    private JMenuItem booksDel;	
    private JMenuItem booksIssue;
    private JMenuItem booksReturn;

    private JMenuItem memView;
    private JMenuItem memAdd;
    private JMenuItem memDel;

    private Library library;

    public MainWindow(Library library) {

        initialize();
        this.library = library;
    } 
    
    public Library getLibrary() {
        return library;
    }

    /**
     * Initialize the contents of the frame.
     */
    private void initialize() {

        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ex) {

        }

        setTitle("Library Management System");

        menuBar = new JMenuBar();
        setJMenuBar(menuBar);

        //adding adminMenu menu and menu items
        adminMenu = new JMenu("Admin");
        menuBar.add(adminMenu);

        adminExit = new JMenuItem("Exit");
        adminMenu.add(adminExit);
        adminExit.addActionListener(this);

        // adding booksMenu menu and menu items
        booksMenu = new JMenu("Books");
        menuBar.add(booksMenu);

        booksView = new JMenuItem("View");
        booksAdd = new JMenuItem("Add");
        booksDel = new JMenuItem("Delete");
        booksIssue = new JMenuItem("Issue");
        booksReturn = new JMenuItem("Return");
        booksMenu.add(booksView);
        booksMenu.add(booksAdd);
        booksMenu.add(booksDel);
        booksMenu.add(booksIssue);
        booksMenu.add(booksReturn);
        for (int i = 0; i < booksMenu.getItemCount(); i++) {
            booksMenu.getItem(i).addActionListener(this);
        }

        // adding membersMenu menu and menu items
        membersMenu = new JMenu("Patrons");
        menuBar.add(membersMenu);

        memView = new JMenuItem("View");
        memAdd = new JMenuItem("Add");
        memDel = new JMenuItem("Delete");

        membersMenu.add(memView);
        membersMenu.add(memAdd);
        membersMenu.add(memDel);

        memView.addActionListener(this);
        memAdd.addActionListener(this);
        memDel.addActionListener(this);

        setSize(800, 500);

        setVisible(true);
        setAutoRequestFocus(true);
        toFront();
        setDefaultCloseOperation(EXIT_ON_CLOSE);
/* Uncomment the following line to not terminate the console app when the window is closed */
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);        

    }	

/* Uncomment the following code to run the GUI version directly from the IDE */
    public static void main(String[] args) throws IOException, LibraryException {
        Library library = LibraryData.load();
        new MainWindow(library);			
    }



    @Override
    public void actionPerformed(ActionEvent ae) {

        if (ae.getSource() == adminExit) {
            System.exit(0);
        } else if (ae.getSource() == booksView) {
            displayBooks();
            
        } else if (ae.getSource() == booksAdd) {
            new AddBookWindow(this);
            
        } else if (ae.getSource() == booksDel) {
        	deleteBookFromGui();
            
        } else if (ae.getSource() == booksIssue) {
            
            
        } else if (ae.getSource() == booksReturn) {
            
            
        } else if (ae.getSource() == memView) {
        	displayPatrons();
            
            
        } else if (ae.getSource() == memAdd) {
            new AddPatronWindow(this);
            
        } else if (ae.getSource() == memDel) {
        	deletePatronFromGui();
            
        }
    }
    
    /**
     * Asks the user for a book ID and soft deletes that book from the GUI
     * <p>
     * Rejects books that are already deleted or are on loan. Saves changes via {@link LibraryData#store(Library)}
     *  and shows error dialogue if writing fails
     */
    private void deleteBookFromGui() {
        String input = JOptionPane.showInputDialog(
                this,
                "Enter Book ID to delete:",
                "Delete Book",
                JOptionPane.QUESTION_MESSAGE
        );
        if (input == null) {
            return;
        }

        int bookId;
        try {
            bookId = Integer.parseInt(input.trim());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "Please enter a valid numeric Book ID.",
                    "Input Error",
                    JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        try {
            Book book = library.getBookByID(bookId);
            if (book.isDeleted()) {
                JOptionPane.showMessageDialog(
                        this,
                        "Book #" + bookId + " is already deleted.",
                        "Delete Failed",
                        JOptionPane.INFORMATION_MESSAGE
                );
                return;
            }
            if (book.isOnLoan() || book.getLoan() != null) {
                JOptionPane.showMessageDialog(
                        this,
                        "Cannot delete Book #" + bookId + " while it is on loan.",
                        "Delete Failed",
                        JOptionPane.ERROR_MESSAGE
                );
                return;
            }

            boolean previousDeleted = book.isDeleted();
            book.setDeleted(true);

            try {
                LibraryData.store(library);
            } catch (IOException ioEx) {
                book.setDeleted(previousDeleted);
                JOptionPane.showMessageDialog(
                        this,
                        "Failed to save changes; rollback applied.\n" + ioEx.getMessage(),
                        "Storage Error",
                        JOptionPane.ERROR_MESSAGE
                );
                return;
            }

            displayBooks();
            JOptionPane.showMessageDialog(
                    this,
                    "Book #" + bookId + " marked as deleted.",
                    "Book Deleted",
                    JOptionPane.INFORMATION_MESSAGE
            );
        } catch (LibraryException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * Asks the user for a patron ID and soft deletes that patron from the GUI
     * <p>
     * Rejects patrons that are already deleted or have books that are on loan. Saves changes via {@link LibraryData#store(Library)}
     *  and shows error dialogue if writing fails
     */
    private void deletePatronFromGui() {
        String input = JOptionPane.showInputDialog(
                this,
                "Enter Patron ID to delete:",
                "Delete Patron",
                JOptionPane.QUESTION_MESSAGE
        );
        if (input == null) {
            return;
        }

        int patronId;
        try {
            patronId = Integer.parseInt(input.trim());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "Please enter a valid numeric Patron ID.",
                    "Input Error",
                    JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        try {
            Patron patron = library.getPatronByID(patronId);
            if (patron.isDeleted()) {
                JOptionPane.showMessageDialog(
                        this,
                        "Patron #" + patronId + " is already deleted.",
                        "Delete Failed",
                        JOptionPane.INFORMATION_MESSAGE
                );
                return;
            }
            if (!patron.getBooks().isEmpty()) {
                JOptionPane.showMessageDialog(
                        this,
                        "Cannot delete Patron #" + patronId + " while they have books on loan.",
                        "Delete Failed",
                        JOptionPane.ERROR_MESSAGE
                );
                return;
            }

            boolean previousDeleted = patron.isDeleted();
            patron.setDeleted(true);

            try {
                LibraryData.store(library);
            } catch (IOException ioEx) {
                patron.setDeleted(previousDeleted);
                JOptionPane.showMessageDialog(
                        this,
                        "Failed to save changes; rollback applied.\n" + ioEx.getMessage(),
                        "Storage Error",
                        JOptionPane.ERROR_MESSAGE
                );
                return;
            }

            displayPatrons();
            JOptionPane.showMessageDialog(
                    this,
                    "Patron #" + patronId + " marked as deleted.",
                    "Patron Deleted",
                    JOptionPane.INFORMATION_MESSAGE
            );
        } catch (LibraryException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public void displayBooks() {
        List<Book> booksList = new ArrayList<>();
        for (Book book : library.getBooks()) {
            if (!book.isDeleted()) {
                booksList.add(book);
            }
        }
        String[] columns = new String[]{"ID", "Title", "Author", "Pub Date", "Publisher", "Status"};

        Object[][] data = new Object[booksList.size()][6];
        for (int i = 0; i < booksList.size(); i++) {
            Book book = booksList.get(i);
            data[i][0] = book.getId();
            data[i][1] = book.getTitle();
            data[i][2] = book.getAuthor();
            data[i][3] = book.getPublicationYear();
            data[i][4] = book.getPublisher();
            data[i][5] = book.getStatus();
        }

        JTable table = new JTable(data, columns);
        table.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int row = table.getSelectedRow();
                if (row >= 0) {
                    Book selectedBook = booksList.get(row);
                    if (selectedBook.isOnLoan()) {
                        Patron patron = selectedBook.getLoan().getPatron();
                        String details =
                                "Patron ID: " + patron.getId()
                                + "\nName: " + patron.getName()
                                + "\nPhone: " + patron.getPhone()
                                + "\nEmail: " + patron.getEmail();
                        JOptionPane.showMessageDialog(
                                MainWindow.this,
                                details,
                                "Patron details are borrowed",
                                JOptionPane.INFORMATION_MESSAGE
                        );
                    }
                }
            }
        });
        this.getContentPane().removeAll();
        this.getContentPane().add(new JScrollPane(table));
        this.revalidate();
        this.repaint();
    }

    
    public void displayPatrons() {
    	List<Patron> patronsList = new ArrayList<>();
    	for (Patron patron : library.getPatrons().values()) {
    		if (!patron.isDeleted()) {
    			patronsList.add(patron);
    		}
    	}
    	String[] columns = {"ID", "Name", "Phone", "Email", "Books on loan"};
    	Object[][] data = new Object[patronsList.size()][5];
    	for (int i = 0; i < patronsList.size(); i++) {
    		Patron patron = patronsList.get(i);
    		data[i][0] = patron.getId();
    		data[i][1] = patron.getName();
    		data[i][2] = patron.getPhone();
    		data[i][3] = patron.getEmail();
    		data[i][4] = patron.getBooks().size();
    	}
    	JTable table = new JTable(data, columns);
    	table.addMouseListener(new MouseAdapter() {
    		@Override
    		public void mouseClicked(MouseEvent e) {
    			int row = table.getSelectedRow();
    			if (row >= 0) {
    				Patron selectedPatron = patronsList.get(row);
    				if (!selectedPatron.getBooks().isEmpty()) {
    					StringBuilder details = new StringBuilder();
    					details.append("Borrowed Books:\n\n");
    					for (Book book : selectedPatron.getBooks()) {
    						details.append(book.getDetailsLong());
    						details.append("\n\n");
    					}
    					JOptionPane.showMessageDialog(MainWindow.this, details.toString(), "Book details are borrowed", JOptionPane.INFORMATION_MESSAGE);
    				}
    			}
    		}
    	});
    	this.getContentPane().removeAll();
    	this.getContentPane().add(new JScrollPane(table));
    	this.revalidate();
    	this.repaint();
    }	
}
