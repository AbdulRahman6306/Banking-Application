package domain;

public class Account {
    private String AccountNumber;
//    private String CustomerName;
    private String CustomerId;
    private String AccountType;
    private Double balance ;

    public Account(String accountNumber, String customerId, String accountType, Double balance) {
        AccountNumber = accountNumber;
//        CustomerName = customerName;
        CustomerId = customerId;
        AccountType = accountType;
        this.balance = balance;
    }


    public String getAccountNumber() {
        return AccountNumber;
    }

    public String getCustomerId() {
        return CustomerId;
    }

    public String getAccountType() {
        return AccountType;
    }

    public Double getBalance() {
        return balance;
    }

    public void setAccountNumber(String accountNumber) {
        AccountNumber = accountNumber;
    }

    public void setCustomerId(String customerId) {
        CustomerId = customerId;
    }

    public void setAccountType(String accountType) {
        AccountType = accountType;
    }

    public void setBalance(Double balance) {
        this.balance = balance;
    }
//    public String getCustomerName() {
//        return CustomerName;
//    }
}
