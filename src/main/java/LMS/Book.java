package LMS;

public class Book {
    int id;
    String name;
    String writer;
    int year;
    int pages;

    public Book(int id, String name, String writer, int year, int pages) {
        this.id = id;
        this.name = name;
        this.writer = writer;
        this.year = year;
        this.pages = pages;
    }

    public String toString() {
        return id + " " + name + " " + writer + " " + year + " " + pages;
    }
}
