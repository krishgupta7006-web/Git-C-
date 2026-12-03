import java.util.ArrayList;

class Book {
    String isbn;
    String title;
    String author;
    double price;

    Book(String isbn, String title, String author, double price) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.price = price;
    }

    void display() {
        IO.println(isbn + " | " + title + " | " + author + " | " + price);
    }
}

void main() {
    ArrayList<Book> books = new ArrayList<>();

    books.add(new Book("B101", "Java", "James", 500));
    books.add(new Book("B102", "Python", "Guido", 600));

    
    String newISBN = "B103";
    boolean exists = false;

    for (Book b : books) {
        if (b.isbn.equals(newISBN)) {
            exists = true;
            break;
        }
    }

    if (!exists) {
        books.add(new Book(newISBN, "C++", "Bjarne", 700));
    }

    
    for (Book b : books) {
        if (b.isbn.equals("B102")) {
            IO.println("Book Found:");
            b.display();
        }
    }

    books.removeIf(b -> b.isbn.equals("B101"));

 
    IO.println("Remaining Books:");

    for (Book b : books) {
        b.display();
    }
}