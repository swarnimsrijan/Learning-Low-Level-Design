package book;

import enums.BookFormat;
import enums.BookStatus;

import java.time.LocalDate;

public class BookItem extends Book {
    private String barcode;
    private LocalDate borrowedDate;
    private LocalDate dueDate;
    private LocalDate dateOfPurchase;
    private LocalDate publicationDate;
    private BookFormat format;
    private BookStatus status;
    private Rack rack;

    public BookItem(Book base,
                    String barcode,
                    LocalDate publicationDate,
                    BookFormat format,
                    Rack rack) {
        super(base.getISBN(), base.getTitle(), base.getSubject(), base.getPublisher(),
                base.getLanguage(), 0, base.getAuthors());
        this.barcode = barcode;
        this.publicationDate = publicationDate;
        this.format = format;
        this.rack = rack;
        this.status = BookStatus.AVAILABLE;
    }

    public boolean checkout() {
        if (status != BookStatus.AVAILABLE) return false;
        status = BookStatus.LOANED;
        borrowedDate = LocalDate.now();
        dueDate = borrowedDate.plusDays(14);
        return true;
    }

    public String getBarcode() {
        return barcode;
    }

    public void setBarcode(String barcode) {
        this.barcode = barcode;
    }

    public LocalDate getBorrowedDate() {
        return borrowedDate;
    }

    public void setBorrowedDate(LocalDate borrowedDate) {
        this.borrowedDate = borrowedDate;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    public LocalDate getDateOfPurchase() {
        return dateOfPurchase;
    }

    public void setDateOfPurchase(LocalDate dateOfPurchase) {
        this.dateOfPurchase = dateOfPurchase;
    }

    public LocalDate getPublicationDate() {
        return publicationDate;
    }

    public void setPublicationDate(LocalDate publicationDate) {
        this.publicationDate = publicationDate;
    }

    public BookFormat getFormat() {
        return format;
    }

    public void setFormat(BookFormat format) {
        this.format = format;
    }

    public BookStatus getStatus() {
        return status;
    }

    public void setStatus(BookStatus status) {
        this.status = status;
    }

    public Rack getRack() {
        return rack;
    }

    public void setRack(Rack rack) {
        this.rack = rack;
    }

    public void markReturned() {
        status = BookStatus.AVAILABLE;
        borrowedDate = null;
        dueDate = null;
    }


}
