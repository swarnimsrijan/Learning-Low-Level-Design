package fine;

import java.time.LocalDate;

public class Fine {
    private double amount;
    private LocalDate createdOn;

    public Fine(double amount) {
        this.amount = amount;
        this.createdOn = LocalDate.now();
    }

    public double getAmount() { return amount; }
}
