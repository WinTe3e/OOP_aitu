package library;

import java.util.ArrayList;

public final class Library {
    private String name = "main library";
    private String address = "astana";
    private ArrayList<Book> books = new ArrayList<>();

    public Library() {
    }

    public Library(String name, String address, ArrayList<Book> books) {
        setName(name);
        setAddress(address);
        setBooks(books);
    }

    public void addBook(Book book) {
        if (book == null || books.contains(book)) {
            System.out.println("missing or duplicate book");
            return;
        }
        this.books.add(book);
    }

    public int countBooks() {
        return books.size();
    }

    public ArrayList<Book> getBooks() {
        return new ArrayList<>(books);
    }

    public void setBooks(ArrayList<Book> books) {
        if (books == null) {
            System.out.println("missing book list");
            return;
        }
        ArrayList<Book> catalog = new ArrayList<>();
        for (Book book : books) {
            if (book == null || catalog.contains(book)) {
                System.out.println("missing or duplicate book");
                return;
            }
            catalog.add(book);
        }
        this.books = catalog;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.isBlank()) {
            System.out.println("enter library name");
            return;
        }
        this.name = name.trim();
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        if (address == null || address.isBlank()) {
            System.out.println("enter address");
            return;
        }
        this.address = address.trim();
    }
}
