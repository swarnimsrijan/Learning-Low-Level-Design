package borrow;

import book.BookItem;
import member.Member;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class BookLending {
    private String id;
    private BookItem bookItem;
    private Member member;
    private LocalDateTime creationDate;
    private LocalDate dueDate;
    private LocalDate returnDate;

    public BookLending(String id, BookItem bookItem, Member member) {
        this.id = id;
        this.bookItem = bookItem;
        this.member = member;
        this.creationDate = LocalDateTime.now();
        this.dueDate = bookItem.getDueDate();
    }

    public void markReturned() {
        this.returnDate = LocalDate.now();
        bookItem.markReturned();
        member.decrementBooksCheckedOut();
    }

    public LocalDate getDueDate() { return dueDate; }
    public LocalDate getReturnDate() { return returnDate; }
}
