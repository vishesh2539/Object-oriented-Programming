// Superclass: Book
class Book {
    String title;
    int publicationYear;

    // Constructor
    Book(String title, int publicationYear) {
        this.title = title;
        this.publicationYear = publicationYear;
    }

    void displayInfo() {
        System.out.println("Book Title: " + title);
        System.out.println("Publication Year: " + publicationYear);
    }
}

// Subclass: Author
class Author extends Book {
    String name;
    String bio;

    // Constructor
    Author(String title, int publicationYear, String name, String bio) {
        super(title, publicationYear); // parent constructor call
        this.name = name;
        this.bio = bio;
    }

    @Override
    void displayInfo() {
        super.displayInfo(); // call Book info
        System.out.println("Author Name: " + name);
        System.out.println("Bio: " + bio);
        System.out.println("---------------------------");
    }
}

// Main class
public class Problem4 {
    public static void main(String[] args) {
        // Creating objects
        Author a1 = new Author(
            "The Java Handbook", 
            2020, 
            "John Doe", 
            "John is a software engineer with 10 years oof Java experience."
        );

        Author a2 = new Author(
            "Learning OOP", 
            2022, 
            "Alice Smith", 
            "Alice is a professor of Computer Science specializing in OOP."
        );

        // Displaying details
        a1.displayInfo();
        a2.displayInfo();
    }
}
