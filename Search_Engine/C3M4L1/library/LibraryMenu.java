package C3M4L1.library;

import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class LibraryMenu {
    private Library library;
    private UserInteractionLogger logger = new UserInteractionLogger();
    private LibrarySerializer serializer = new LibrarySerializer();  // Added serializer

    public LibraryMenu(Library library) {
        this.library = library;

        // Load the library data when the program starts
        List<Book> books = serializer.loadLibrary("src/resources/data/library.ser");
        if (books != null) {
            library.setBooks(books);
            System.out.println("Library loaded successfully.");
        } else {
            System.out.println("No saved library found. Loading default books.");
            library.loadBooks("src/resources/data/books.txt");
        }
    }

    public void displayMenu() {
        Scanner scanner = new Scanner(System.in);
        // TODO 13: while loop to keep menu active
        while (true) {
            // TODO 14: display menu options
            System.out.println("\n===== Library Menu =====");
            System.out.println("1. View all books");
            System.out.println("2. Sort books by title");
            System.out.println("3. Sort books by author");
            System.out.println("4. Sort books by publication year");
            System.out.println("5. Search for a book by keyword");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            // TODO 15: read user choice and handle with switch
            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    library.viewAllBooks();
                    break;
                case 2:
                    SortUtil.bubbleSort(library.getBooks(), Comparator.comparing(Book::getTitle));
                    library.viewAllBooks();
                    break;
                case 3:
                    SortUtil.insertionSort(library.getBooks(), Comparator.comparing(Book::getAuthor));
                    library.viewAllBooks();
                    break;
                case 4:
                    SortUtil.quickSort(library.getBooks(), Comparator.comparing(Book::getPublicationYear), 0, library.getBooks().size() - 1);
                    library.viewAllBooks();
                    break;
                case 5:
                    System.out.print("Enter keyword: ");
                    String keyword = scanner.nextLine();
                    Book found = library.searchBookByKeyword(keyword);
                    if (found != null) {
                        System.out.println("Found: " + found);
                    } else {
                        System.out.println("No book found with that keyword.");
                    }
                    break;
                case 6:
                    System.out.println("Exiting program...");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
}






