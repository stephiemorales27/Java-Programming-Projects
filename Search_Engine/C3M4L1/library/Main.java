package C3M4L1.library;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        Library library = new Library();

        LibrarySerializer serializer = new LibrarySerializer();

        String serFile = "src/resources/data/library.ser";
        String booksFile = "src/resources/data/books.txt";

        // carga desde .ser o desde books.txt
        List<Book> books = serializer.loadLibrary(serFile);

        if (books != null) {
            library.setBooks(books);
            System.out.println("Library loaded successfully from " + serFile);
        } else {
            System.out.println("Loading data from books.txt...");
            library.loadBooks(booksFile);
        }

        // menu
        LibraryMenu menu = new LibraryMenu(library);
        menu.displayMenu();

        // guarda UNA sola vez al salir
        serializer.saveLibrary(library.getBooks(), serFile);
        System.out.println("Library saved successfully to " + serFile);
    }
}


        //UserInteractionLogger logger = new UserInteractionLogger();

        //logger.log("Program started and menu displayed.");
        // library.viewAllBooks();
        //logger.log("Viewed all books.");

        //SortUtil.bubbleSort(library.getBooks(), Comparator.comparing(Book::getTitle));
        //logger.log("Sorted books by title.");


        //Scanner scanner = new Scanner(System.in);
        //System.out.print("Enter a keyword to search (title, author, or year): ");
        //String keyword = scanner.nextLine();

        //Book foundBook = library.searchBookByKeyword(keyword);

        //if (foundBook != null) {
        //System.out.println("Book found: " + foundBook);
        //} else {
        //  System.out.println("Book not found.");







