import java.util.ArrayList;

// Book class (Independent object)
class Book {
    private String title;
    private String author;

    // Constructor
    public Book(String title, String author) {
        this.title = title;
        this.author = author;
    }

    // Display book details
    public void displayBook() {
        System.out.println("Book: " + title + " | Author: " + author);
    }
}

// Library class (Aggregates Book objects)
class Library {
    private String name;
    private ArrayList<Book> books; // Aggregation

    // Constructor
    public Library(String name) {
        this.name = name;
        this.books = new ArrayList<>();
    }

    // Add a book to the library
    public void addBook(Book book) {
        books.add(book);
    }

    // Display all books in the library
    public void showLibraryBooks() {
        System.out.println("\nLibrary: " + name + " has following books:");
        for (Book b : books) {
            b.displayBook();
        }
    }
}

// Main class
public class AggregationExample {
    public static void main(String[] args) {
        // Independent Book objects
        Book b1 = new Book("The Alchemist", "Paulo Coelho");
        Book b2 = new Book("Java Programming", "James Gosling");
        Book b3 = new Book("Wings of Fire", "A.P.J. Abdul Kalam");

        // Libraries
        Library lib1 = new Library("City Library");
        Library lib2 = new Library("College Library");

        // Adding books to libraries
        lib1.addBook(b1);
        lib1.addBook(b2);

        lib2.addBook(b2); // same book can exist in another library
        lib2.addBook(b3);

        // Show books in each library
        lib1.showLibraryBooks();
        lib2.showLibraryBooks();
    }
}
