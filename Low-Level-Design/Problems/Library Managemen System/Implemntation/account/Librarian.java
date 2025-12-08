package account;

import common.Person;
import member.Member;

public class Librarian extends Account {

    public Librarian(String id, String password, Person person) {
        super(id, password, person);
    }

    public void blockMember(Member member) {
        member.block();
    }

    public void unblockMember(Member member) {
        member.unblock();
    }
}
