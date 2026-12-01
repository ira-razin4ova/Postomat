package org.example.billing;

import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class TransactionTest {

    @Test
    void when_createTransactionalDebit_then_success() {
        Account account = Account.createAccount(UUID.randomUUID(), 1000);
        Transaction tx = Transaction.createTransactionalDebit(account, 100);
        assertEquals(900, account.getBalance());
        assertEquals(100, tx.getAmount());
        assertEquals(OperationType.DEBIT, tx.getOperationType());
    }

    @Test
    void when_createTransactionalDebit_then_exception () {
        Account account = Account.createAccount(UUID.randomUUID(), 100);

        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            Transaction tx= Transaction.createTransactionalDebit(account, 200);
        });

        assertEquals("Недостаточно средств", exception.getMessage());
        assertTrue(exception.getMessage().contains("Недостаточно"));
        assertEquals(100, account.getBalance());
    }

    @Test
    void when_createTransactionalTopUp_then_success() {
        Account account = Account.createAccount(UUID.randomUUID(), 100);
        Transaction tx = Transaction.createTransactionalTopUp(account, 100);
        assertEquals(200, account.getBalance());
        assertEquals(100, tx.getAmount());
        assertEquals(OperationType.TOP_UP, tx.getOperationType());
    }

    @Test
    void when_historyTransactional_then_return_list() {

        Account account = Account.createAccount(UUID.randomUUID(), 100);

        Transaction.createTransactionalTopUp(account, 100);
        Transaction.createTransactionalTopUp(account, 100);

        List <Transaction> resultHistory = Transaction.historyTransactional(account.getId());

        assertEquals(2, resultHistory.size());
        assertEquals(300, account.getBalance());
    }

    @Test
    void when_historyTransactional_then_return_list_is_empty() {

        Account account = Account.createAccount(UUID.randomUUID(), 100);

        List <Transaction> resultHistory = Transaction.historyTransactional(account.getId());

        assertEquals(0, resultHistory.size());
        assertEquals(100, account.getBalance());
    }
}