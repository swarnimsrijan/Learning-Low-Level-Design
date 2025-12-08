package member;

import java.time.LocalDate;

public class LibraryCard {
    private String cardNumber;
    private String barcode;
    private LocalDate issuedAt;
    private boolean active;

    public LibraryCard(String cardNumber, String barcode) {
        this.cardNumber = cardNumber;
        this.barcode = barcode;
        this.issuedAt = LocalDate.now();
        this.active = true;
    }

    public boolean isActive() { return active; }
    public String getCardNumber() { return cardNumber; }
}
