package LMS;

import java.util.List;

public class MainApp {
    public static void main(String[] args) {

        Library lib = new Library();

        lib.addBook(new Book(1, "Java", "James Gosling", 2019, 450));
        lib.addBook(new Book(2, "Advanced Java", "James Gosling", 2022, 600));
        lib.addBook(new Book(3, "Python", "Guido", 2021, 500));
        lib.addBook(new Book(4, "Clean Code", "Robert Martin", 2018, 400));

        List<Book> byAuthor = lib.findByAuthor("James Gosling");
        for (Book b : byAuthor) {
            System.out.println(b);
        }

        List<Book> latest = lib.findLatestBooks(2020);
        for (Book b : latest) {
            System.out.println(b);
        }

        List<Book> filtered = lib.filterBooks(2019, 450, "gos");
        for (Book b : filtered) {
            System.out.println(b);
        }
    }
}
