package domain;

import java.time.LocalDateTime;

public class Transaction {
    private String Id;
    private Type type;
    private String AccountNumber;

    public Transaction(String accountNumber, Double amount, String id, String note, LocalDateTime timeStamp, Type type) {
        Id = id;
        this.type = type;
        AccountNumber = accountNumber;
        Amount = amount;
        TimeStamp = timeStamp;
        Note = note;
    }

    private Double Amount;
    private LocalDateTime TimeStamp;
    private String Note;

    public String getId() {
        return Id;
    }

    public void setId(String id) {
        Id = id;
    }

    public Type getType() {
        return type;
    }

    public void setType(Type type) {
        this.type = type;
    }

    public String getAccountNumber() {
        return AccountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        AccountNumber = accountNumber;
    }

    public Double getAmount() {
        return Amount;
    }

    public void setAmount(Double amount) {
        Amount = amount;
    }

    public LocalDateTime getTimeStamp() {
        return TimeStamp;
    }

    public void setTimeStamp(LocalDateTime timeStamp) {
        TimeStamp = timeStamp;
    }

    public String getNote() {
        return Note;
    }

    public void setNote(String note) {
        Note = note;
    }
}
