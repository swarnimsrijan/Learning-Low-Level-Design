package account;

import common.Person;
import enums.AccountStatus;

public abstract class Account {
    private String id;
    private String password;
    private AccountStatus status;
    private Person person;

    protected Account(String id, String password, Person person) {
        this.id = id;
        this.password = password;
        this.person = person;
        this.status = AccountStatus.ACTIVE;
    }

    public void resetPassword(String newPassword) {
        this.password = newPassword;
    }

    public String getId() { return id; }
    public AccountStatus getStatus() { return status; }
    public void setStatus(AccountStatus status) { this.status = status; }
    public Person getPerson() { return person; }
}
