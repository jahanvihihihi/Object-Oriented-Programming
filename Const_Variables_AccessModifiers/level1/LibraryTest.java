class Book {
    String title, author;
    double price;
    boolean available;

    Book(String title, String author, double price, boolean available) {
        this.title = title;
        this.author = author;
        this.price = price;
        this.available = available;
    }

    void borrowBook() {
        if (available) {
            available = false;
            System.out.println(title + " borrowed successfully.");
        } else {
            System.out.println(title + " is not available.");
        }
    }

    void display() {
        System.out.println(title + " | " + author + " | $" + price + " | Available: " + available);
    }
}

public class LibraryTest {
    public static void main(String[] args) {
        Book b1 = new Book("Java Programming", "James Gosling", 499.99, true);
        Book b2 = new Book("Data Structures", "Mark Allen", 299.50, true);

        b1.display();
        b1.borrowBook();
        b1.display();
        b1.borrowBook();
    }
}
