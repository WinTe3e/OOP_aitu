package library;

import java.time.LocalDateTime;
import java.util.UUID;

public final class Book {
    private static int totalBooks;

    private final String id = UUID.randomUUID().toString();
    private String title = "Untitled";
    private int pages = 1;
    private double price;
    private Reader reader;
    private LocalDateTime loanTime;

    public Book() {
        this("Untitled");
    }

    public Book(String title) {
        this(title, 1, 0);
    }

    public Book(String title, int pages, double price) {
        this(title, pages, price, null, null);
    }

    public Book(String title, int pages, double price, Reader reader, LocalDateTime loanTime) {
        setTitle(title);
        setPages(pages);
        setPrice(price);
        if (reader != null && loanTime != null) {
            this.reader = reader;
            this.loanTime = loanTime;
        } else if (reader != null || loanTime != null) {
            System.out.println("missing reader or loan time, book still available");
        }
        totalBooks++;
    }

    public static int getTotalBooks() {
        return totalBooks;
    }

    public double priceWithDiscount(int percent) {
        if (percent < 0 || percent > 100) {
            System.out.println("discount must be 0 to 100");
            return price;
        }
        double discount = price * (percent / 100.0);
        return price - discount;
    }

    public boolean loanBook(Reader user) {
        if (user == null || reader != null) {
            return false;
        }
        setReader(user);
        return true;
    }

    public boolean returnBook(Reader user) {
        if (user == null || reader != user) {
            return false;
        }
        setReader(null);
        return true;
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        if (title == null || title.isBlank()) {
            System.out.println("enter a title");
            return;
        }
        this.title = title.trim();
    }

    public int getPages() {
        return pages;
    }

    public void setPages(int pages) {
        if (pages < 1) {
            System.out.println("pages must be at least 1");
            return;
        }
        this.pages = pages;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        if (!Double.isFinite(price) || price < 0) {
            System.out.println("invalid price");
            return;
        }
        this.price = price;
    }

    public Reader getReader() {
        return reader;
    }

    public void setReader(Reader reader) {
        if (this.reader != null && reader != null) {
            System.out.println("return the book first");
            return;
        }
        this.reader = reader;
        if (reader == null) {
            this.loanTime = null;
        } else {
            this.loanTime = LocalDateTime.now().withNano(0);
        }
    }

    public LocalDateTime getLoanTime() {
        return loanTime;
    }

    public void setLoanTime(LocalDateTime loanTime) {
        if (reader == null || loanTime == null) {
            System.out.println("missing reader or loan time");
            return;
        }
        this.loanTime = loanTime;
    }
}
