package org.example.billing;

import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
public class User {
    private UUID id;
    private String firstName;
    private String lastName;
    private Account account;

    private User(String firstName, String lastName) {
        this.id = UUID.randomUUID();
        this.firstName = firstName;
        this.lastName = lastName;
    }

    public static User createUser (String firstName, String lastName, int balance) {
        User user = new User(firstName, lastName);
        user.setAccount(Account.createAccount(user.getId(), balance));
        return user;
    }

    public int getMyBalance () {
       return account.getBalance();
    }
}
