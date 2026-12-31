package library;

import java.util.ArrayList;
import java.util.Scanner;

//public class Main {
//
//    public static void main(String[] args) {
//        Scanner scan = new Scanner(System.in);
//        System.out.print("reader name: ");
//        String name = "";
//        while (scan.hasNextLine()) {
//            name = scan.nextLine().strip();
//            if (!name.isEmpty()) {
//                break;
//            }
//            System.out.print("enter a name: ");
//        }
//        if (name.isEmpty()) {
//            return;
//        }
//
//        Reader user = new Reader(name, 18);
//        Reader guest =  new Reader();
//        Library library = new Library("Library1", "aitu", new ArrayList<>());
//        Library secondLibrary = new Library();
//
//
//        System.out.println("libraries: " + library.getName() + " and " + secondLibrary.getName());
//        user.birthday();
//        System.out.println("reader: " + user.getName() + ", age after birthday: " + user.getAge());
//
//        Book first = new Book();
//        System.out.println("before: " + first.getTitle() + ", price: " + first.getPrice());
//
//        first.setTitle("Dune");
//        first.setPages(412);
//        first.setPrice(5000);
//
//        System.out.println("after: " + first.getTitle() + ", price: " + first.getPrice());
//        System.out.println("price after 10% off: " + first.priceWithDiscount(10) + " tg");
//
//        Book[] books = {
//            first,
//            new Book("The Hobbit", 310, 4200),
//             new Book("1984",328, 3500)
//        };
//        System.out.println();
//        System.out.println("library: " + library.getName() + ", " + library.getAddress());
//        for (Book book : books) {
//            library.addBook(book);
//            System.out.println(book.getTitle() + " | " + book.getPages() + " pages | " + book.getPrice() + " tg");
//        }
//        System.out.println("books in catakog: " + library.countBooks());
//        System.out.println("books created: " + Book.getTotalBooks());
//
//
//        boolean loaned = first.loanBook(user);
//        System.out.println();
//
//        System.out.println("loan " + first.getTitle() + " to " + user.getName() + ": " + loaned);
//        System.out.println("loan time: " + first.getLoanTime());
//        System.out.println("books on loan: " + user.countBooks(library));
//
//        boolean secondLoan = first.loanBook(guest);
//        boolean guestReturn = guest.returnBook(first);
//
//        System.out.println("second loan allowed: " + secondLoan);
//        System.out.println("guest return allowed: " + guestReturn);
//
//        assert user.countBooks(library) == 1;
//
//        boolean returned = user.returnBook(first);
//
//        System.out.println("book returned: " + returned);
//        System.out.println("still on loan: " + user.countBooks(library));
//
//        assert user.countBooks(library) == 0;
//    }
//}
