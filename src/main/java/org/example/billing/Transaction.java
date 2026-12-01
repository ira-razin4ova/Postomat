package org.example.billing;

import lombok.Getter;

import java.time.LocalDateTime;
import java.util.*;


@Getter
public class Transaction {

    private Account account;
    private int amount;
    private OperationType operationType;
    private LocalDateTime createdAt;

    private static final Map<UUID, List<Transaction>> mapTransactionalUser = new HashMap<>();

    private Transaction(Account from, int amount, OperationType operationType) {
        this.account = from;
        this.amount = amount;
        this.operationType = operationType;
        this.createdAt = LocalDateTime.now();
    }

    public static Transaction createTransactionalDebit(Account account, int amount) {
        if (account.getBalance() < amount) {
            throw new RuntimeException("Недостаточно средств");
        }

        Transaction transaction = debitTransaction(account, amount);
        mapTransactionalUser.computeIfAbsent(account.getId(), k -> new ArrayList<>())
                .add(transaction);
        return transaction;
    }

    public static Transaction createTransactionalTopUp(Account account, int amount) {
        Transaction transaction = topUpTransaction(account, amount);
        mapTransactionalUser.computeIfAbsent(account.getId(), k -> new ArrayList<>()
        ).add(transaction);
        return transaction;
    }

    public static List<Transaction> historyTransactional(UUID id) {
        List<Transaction> resultOperation = mapTransactionalUser.getOrDefault(id, Collections.emptyList());
        return resultOperation.stream()
                .sorted(Comparator.comparing(Transaction::getCreatedAt).reversed())
                .toList();
    }

    private static Transaction debitTransaction(Account account, int amount) {
        Account.accountDebit(account, amount);
        return new Transaction(account, amount, OperationType.DEBIT);

    }

    private static Transaction topUpTransaction(Account account, int amount) {
        Account.accountTopUp(account, amount);
        return new Transaction(account, amount, OperationType.TOP_UP);

    }
}
