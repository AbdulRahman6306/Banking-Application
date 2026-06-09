package repository;

import domain.Account;

import java.util.*;

public class AccountRepository {
    private  static Map<String, Account> accountsByNumber = new HashMap<>();
    public void save(Account account){
        accountsByNumber.put(account.getAccountNumber(), account);
    }

    public static List<Account> findAll() {
        return new ArrayList<>(accountsByNumber.values());
    }

    public static Optional<Account> findByNumber(String accountNumber){
        return Optional.ofNullable(accountsByNumber.get(accountNumber));
    }
}
