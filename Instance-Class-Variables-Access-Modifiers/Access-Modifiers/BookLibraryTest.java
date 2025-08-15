// Parent class
class Book {
    // Access modifiers
    public String ISBN;         // Accessible anywhere
    protected String title;     // Accessible within package & subclasses
    private String author;      // Accessible only inside this class

    // Constructor
    public Book(String ISBN, String title, String author) {
        this.ISBN = ISBN;
        this.title = title;
        this.author = author;
    }

    // Getter for author
    public String getAuthor() {
        return author;
    }

    // Setter for author
    public void setAuthor(String author) {
        this.author = author;
    }

    // Method to display details
    public void displayBookDetails() {
        System.out.println("ISBN: " + ISBN);
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
    }
}

// Subclass
class EBook extends Book {
    private double fileSizeMB;

    // Constructor
    public EBook(String ISBN, String title, String author, double fileSizeMB) {
        super(ISBN, title, author);
        this.fileSizeMB = fileSizeMB;
    }

    // Display eBook details using inherited variables
    public void displayEBookDetails() {
        // Accessing public variable from superclass
        System.out.println("EBook ISBN: " + ISBN);

        // Accessing protected variable from superclass
        System.out.println("EBook Title: " + title);

        // Cannot directly access 'author' here (it's private in Book class)
        System.out.println("EBook Author: " + getAuthor());

        System.out.println("File Size: " + fileSizeMB + " MB");
    }
}

public class BookLibraryTest {
    public static void main(String[] args) {
        // Create Book object
        Book b1 = new Book("978-0135166307", "Effective Java", "Joshua Bloch");
        System.out.println("=== Book Details ===");
        b1.displayBookDetails();

        // Modify author using setter
        b1.setAuthor("J. Bloch");
        System.out.println("\nUpdated Book Details:");
        b1.displayBookDetails();

        // Create EBook object
        EBook eb1 = new EBook("978-1492056270", "Java Cookbook", "Ian Darwin", 5.8);
        System.out.println("\n=== EBook Details ===");
        eb1.displayEBookDetails();
    }
}
 