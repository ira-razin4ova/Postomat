package org.example.billing;

import lombok.Getter;
import lombok.Setter;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Setter
@Getter
public class Account {

    private UUID id;
    private int balance;

    private static final Map<UUID, Account> mapAccount = new HashMap<>();

    private Account(int balance) {
        this.id = UUID.randomUUID();
        this.balance = balance;
    }

    public static Account createAccount(UUID userId, int balance) {
        Account account = new Account(balance);
        mapAccount.put(userId, account);
        return account;
    }

    public static void accountDebit(Account account, int amount) {
        int balanceAccount = account.getBalance();
        int newBalance = balanceAccount - amount;
        account.setBalance(newBalance);
    }

    public static void accountTopUp(Account account, int amount) {
        int balanceAccount = account.getBalance();
        int newBalance = balanceAccount + amount;
        account.setBalance(newBalance);
    }
}
