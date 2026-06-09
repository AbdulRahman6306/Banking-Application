package service;

import domain.Account;
import domain.Transaction;

import java.util.List;

public interface BankService {
    String openAccount(String name, String id, String accountType);

    List<Account> AccountsList();

    void Deposit(String accountNumber, Double amount, String note);

    void Withdraw(String accountNumber, Double amount);

    void transfer(String from, String to, Double amount);

    List<Transaction> getStatement(String account);

    void SearchAccountByAccountNumber(String accountNumber);
}
