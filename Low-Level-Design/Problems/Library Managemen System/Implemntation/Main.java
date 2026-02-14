import book.*;
import common.Address;
import common.Person;
import enums.BookFormat;
import java.lang.reflect.Member;
import java.time.LocalDate;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Setup core components
        Catalog catalog = new Catalog();
        Address address = new Address("Some Street", "City", "State", "00000", "Country");
        Library library = new Library("My Library", address, catalog);

        BookItemRepository bookRepo = new BookItemRepository();
        MemberRepository memberRepo = new MemberRepository();

        LibraryService libraryService = new LibraryService(
                library, bookRepo, memberRepo, new SimpleDailyFineStrategy(2.0));

        // Create a book and add copies
        Author author = new Author("Robert Martin", "Clean code guy");
        Book base = new Book("ISBN-123", "Clean Code", "Programming",
                "Prentice Hall", "EN", 464, List.of(author));

        Rack rack = new Rack(1, "A1");
        BookItem copy1 = new BookItem(base, "BARCODE-1", LocalDate.of(2008, 8, 1),
                BookFormat.HARDCOVER, rack);

        catalog.addBookItem(copy1);
        bookRepo.save(copy1);

        // Create a member
        Person person = new Person("Srijan", address, "srijan@example.com", "9999999999");
        Member member = new Member("mem1", "pass", person, new LibraryCard("CARD-1", "CARD-BAR"));
        memberRepo.save(member);

        // Search
        System.out.println("Search by title: " + libraryService.searchByTitle("Clean Code").size());

        // Checkout
        var lending = libraryService.checkoutBook("lend1", "BARCODE-1", "mem1");
        System.out.println("Book due on: " + lending.getDueDate());

        // Simulate late return (in real code you’d change system date or modify object)
        // For demonstration, assume same day return -> no fine
        libraryService.returnBook("lend1", com.example.library.payment.PaymentFactory.PaymentType.CASH)
                .ifPresent(f -> System.out.println("Fine collected: " + f.getAmount()));
    }
}