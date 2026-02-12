package LMS;

import java.util.ArrayList;

public class Library {

    ArrayList<Book> list = new ArrayList<>();

    public void addBook(Book b) {
        list.add(b);
    }

    public ArrayList<Book> findByAuthor(String name) {
        ArrayList<Book> result = new ArrayList<>();
        for (Book b : list) {
            if (b.writer.equalsIgnoreCase(name)) {
                result.add(b);
            }
        }
        return result;
    }

    public ArrayList<Book> findLatestBooks(int year) {
        ArrayList<Book> result = new ArrayList<>();
        for (Book b : list) {
            if (b.year > year) {
                result.add(b);
            }
        }
        return result;
    }

    public ArrayList<Book> filterBooks(int year, int minPages, String key) {
        ArrayList<Book> result = new ArrayList<>();
        for (Book b : list) {
            if (b.year > year && b.pages >= minPages && b.writer.toLowerCase().contains(key.toLowerCase())) {
                result.add(b);
            }
        }
        return result;
    }
}
