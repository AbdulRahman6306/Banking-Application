package service.imp;
import domain.Account;
import domain.Customer;
import domain.Transaction;
import domain.Type;
import repository.AccountRepository;
import repository.CustomerRepository;
import repository.TransactionRepository;
import service.BankService;

import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

public class BankServiceImpl implements BankService{

    private final AccountRepository accountRepository = new AccountRepository();
    private final TransactionRepository transactionRepository = new TransactionRepository();

    @Override
    public String openAccount(String name, String id, String accountType) {
        String CustomerId = UUID.randomUUID().toString();

        // Change Latter --> 10+1=AC11
//        String AccountNumber = UUID.randomUUID().toString();
        String AccountNumber = getAccountNumber();
        Account account = new Account(AccountNumber,CustomerId, accountType, (double) 0);

        accountRepository.save(account);

        return AccountNumber;
    }

    @Override
    public List<Account> AccountsList() {
        return AccountRepository.findAll().stream()
                .sorted(Comparator.comparing(Account::getAccountNumber))
                .collect(Collectors.toList())
                ;
    }

    @Override
    public void Deposit(String accountNumber, Double amount, String note) {
        Account account  = AccountRepository.findByNumber(accountNumber)
                .orElseThrow(() -> new RuntimeException("Acount not found " + accountNumber));
        account.setBalance(account.getBalance() + amount);
        Transaction transaction = new Transaction(account.getAccountNumber(), amount, UUID.randomUUID().toString(), note, LocalDateTime.now(), Type.DEPOSITIVE);

        transactionRepository.add(transaction);

    }

    @Override
    public void Withdraw(String accountNumber, Double amount) {
        Account account = AccountRepository.findByNumber(accountNumber)
                .orElseThrow(() -> new RuntimeException("Account not Found " +accountNumber));
        account.setBalance(account.getBalance() - amount);
        Transaction transaction = new Transaction(account.getAccountNumber(), amount, UUID.randomUUID().toString(), "withdraw", LocalDateTime.now(), Type.WITHDRAW);

        transactionRepository.add(transaction);
    }

    @Override
    public void transfer(String from, String to, Double amount) {
        if(from.equals(to)){
            throw new RuntimeException("Cannot to transfer to won account");
        }
        Account fromAccount = AccountRepository.findByNumber(from)
                .orElseThrow(() -> new RuntimeException("Acount not Found "+from));
        Account toAccount = AccountRepository.findByNumber(to)
                .orElseThrow(()-> new RuntimeException("Account not found" + to));

        if(fromAccount.getBalance() < 0){
            throw new RuntimeException("Insufficient Amount");
        }
        fromAccount.setBalance(fromAccount.getBalance() - amount);
        toAccount.setBalance(toAccount.getBalance() + amount);
        Transaction fromtransaction = new Transaction(fromAccount.getAccountNumber(), amount, UUID.randomUUID().toString(), "Transfer", LocalDateTime.now(), Type.TRANSACTION_OUT);
        transactionRepository.add(fromtransaction);

        Transaction totransaction = new Transaction(toAccount.getAccountNumber(), amount, UUID.randomUUID().toString(), "Transfer", LocalDateTime.now(), Type.TRANSACTION_IN);
        transactionRepository.add(totransaction);
    }

    @Override
    public List<Transaction> getStatement(String account) {
        return transactionRepository.findByAccount(account).stream()
                .sorted(Comparator.comparing(Transaction::getTimeStamp))
                .collect(Collectors.toList());

    }

    @Override
    public void SearchAccountByAccountNumber(String accountNumber) {
        Account account = AccountRepository.findByNumber(accountNumber)
                .orElseThrow(()-> new RuntimeException("Account Not Found" + accountNumber));

        Customer customer = CustomerRepository.findById(accountNumber)
                .orElseThrow(() -> new RuntimeException("Customer Not Found"));

        System.out.println(account.getAccountNumber()+"\n"+customer.getName()+"\n"+account.getAccountType()+"\n"+account.getCustomerId()+"\n"+account.getBalance()+"\n"+customer.getEmail());

    }


    private String getAccountNumber() {
        int size = accountRepository.findAll().size() + 1;
        String AccountNumber = String.format("AC%06d", size);
        return AccountNumber;
    }
}
