package borrow;

import book.BookItem;
import enums.ReservationStatus;
import member.Member;

import java.time.LocalDateTime;

public class BookReservation {
    private String id;
    private BookItem bookItem;
    private Member member;
    private LocalDateTime creationDate;
    private ReservationStatus status;

    public BookReservation(String id, BookItem bookItem, Member member) {
        this.id = id;
        this.bookItem = bookItem;
        this.member = member;
        this.creationDate = LocalDateTime.now();
        this.status = ReservationStatus.PENDING;
    }

    public ReservationStatus getStatus() { return status; }

    public void markCompleted() { this.status = ReservationStatus.COMPLETED; }
    public void cancel() { this.status = ReservationStatus.CANCELED; }

    public BookItem getBookItem() { return bookItem; }
    public Member getMember() { return member; }
}
