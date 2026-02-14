package member;


import account.Account;
import common.Person;
import enums.AccountStatus;

public class Member extends Account {

    private LibraryCard libraryCard;
    private int totalBooksCheckedOut;

    public Member(String id, String password, Person person, LibraryCard libraryCard) {
        super(id, password, person);
        this.libraryCard = libraryCard;
    }

    public void incrementBooksCheckedOut() { totalBooksCheckedOut++; }
    public void decrementBooksCheckedOut() { totalBooksCheckedOut--; }
    public int getTotalBooksCheckedOut() { return totalBooksCheckedOut; }

    public LibraryCard getLibraryCard() { return libraryCard; }

    public void block() { setStatus(AccountStatus.BLACKLISTED); }
    public void unblock() { setStatus(AccountStatus.ACTIVE); }
}
