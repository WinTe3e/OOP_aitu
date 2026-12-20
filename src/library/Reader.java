package library;

import java.util.ArrayList;
import java.util.UUID;

public final class Reader {
    private final String id = UUID.randomUUID().toString();
    private String name = "Guest";
    private int age;

    public Reader() {
        this("Guest");
    }

    public Reader(String name) {
        this(name, 0);
    }

    public Reader(String name, int age) {
        setName(name);
        setAge(age);
    }
    public ArrayList<Book> getBooks(Library library) {
        ArrayList<Book> books = new ArrayList<>();
        for (Book book : library.getBooks()) {
            if (book.getReader() == this) {
                books.add(book);
            }
        }
        return books;
    }

    public int countBooks(Library library) {
        return getBooks(library).size();
    }

    public boolean returnBook(Book book) {
        return book.returnBook(this);
    }

    public void birthday() {
        setAge(age + 1);
    }

    public String getName() {
        return name;
    }

    public String getId() {
        return id;
    }

    public void setName(String name) {
        if (name == null || name.isBlank()) {
            System.out.println("enter a name");
            return;
        }
        this.name = name.trim();
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age < 0) {
            System.out.println("invalid age");
            return;
        }
        this.age = age;
    }
}
