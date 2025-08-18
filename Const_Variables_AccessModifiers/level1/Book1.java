class Book {
    public String ISBN;
    protected String title;
    private String author;

    Book(String ISBN, String title, String author) {
        this.ISBN = ISBN;
        this.title = title;
        this.author = author;
    }

    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }
}

class EBook extends Book {
    String format;
    EBook(String ISBN, String title, String author, String format) {
        super(ISBN, title, author);
        this.format = format;
    }
    void display() {
        System.out.println(ISBN + " | " + title + " | " + getAuthor() + " | " + format);
    }
}

public class Book1 {
    public static void main(String[] args) {
        Book b = new Book("111", "Java Basics", "James");
        System.out.println(b.ISBN + " | " + b.title + " | " + b.getAuthor());

        EBook eb = new EBook("222", "OOP in Java", "Martin", "PDF");
        eb.display();
    }
}
