package app;

import service.BankService;
import service.imp.BankServiceImpl;

import java.util.Scanner;

public class Main {
    static void main(String[] args) {
        System.out.println("Welcome to console Bank");
        Scanner sc = new Scanner(System.in);
        BankService bankService = new BankServiceImpl();
        boolean running = true;
        while(running){
            System.out.println("""
                1. Open Account
                2. Depositive
                3. Withdraw
                4. Transfer
                5. Account Statement
                6. List Accounts
                7. Search Account By Customer Name
                0. Exit
                """);

            System.out.print("CHOICE : ");
            String choice = sc.nextLine().trim();
            System.out.println("CHOICE : "+choice);
            switch (choice){
                case "1" -> openAccount(sc, bankService);
                case "2" -> depositive(sc, bankService);
                case "3" -> withdraw(sc, bankService);
                case "4" -> transfer(sc, bankService);
                case "5" -> accountStatement(sc, bankService);
                case "6" -> listAccount(sc, bankService);
                case "7" -> searchAccount(sc,bankService);
                case "0" -> running = false;
            }
        }


    }

    private static void openAccount(Scanner sc,BankService bankService) {
        System.out.println("Customer Name : ");
        String name = sc.nextLine().trim();
        System.out.println("Customer email : ");
        String email = sc.nextLine().trim();
        System.out.println("Account Type (saving/current) : ");
        String type = sc.nextLine().trim();
        System.out.println("Initial Depositive (Optional, Blank for 0) : ");
        String amountStr = sc.nextLine().trim();
        double initial = Double.parseDouble(amountStr);
        String accountNumber = bankService.openAccount(name, email, type);

        if(initial > 0){
            bankService.Deposit(accountNumber, initial, "Initial Deposit");
        }
        System.out.println("Account Opened " + accountNumber);

    }

    private static void depositive(Scanner sc, BankService bankService) {
        System.out.println("Account Number ");
        String accountNumber = sc.nextLine().trim();
        System.out.println("Deposit Amount ");
        Double amount = sc.nextDouble();
        System.out.println("Want to Add any Note (YES/NO) ");
        String choice = sc.nextLine().trim();
        String note;
        if(choice.equals("yes") || choice.equals("YES")){
            note = sc.nextLine().trim();
        }
        else{
            note = "None";
        }
        System.out.println("Amount Successfully Deposited !");

        bankService.Deposit(accountNumber, amount, note);

    }

    private static void withdraw(Scanner sc, BankService bankService) {
        System.out.println("Account Number ");
        String accountNumber = sc.nextLine().trim();
        System.out.println("Account Type (SAVING/CURRENT) ");
        String type = sc.nextLine().trim();
        System.out.println("Amount");
        Double amount = sc.nextDouble();
        bankService.Withdraw(accountNumber, amount);
        System.out.println("Amount Withdrawn Successfully !");
    }

    private static void transfer(Scanner sc, BankService bankService) {
        System.out.println("from Account");
        String from = sc.nextLine().trim();
        System.out.println("to Account");
        String to = sc.nextLine().trim();
        System.out.println("Amount");
        Double amount = sc.nextDouble();

        bankService.transfer(from, to , amount);
    }

    private static void accountStatement(Scanner sc, BankService bankService) {
        System.out.println("Account Number ");
        String account = sc.nextLine().trim();
        bankService.getStatement(account).forEach(t->{
            System.out.println(t.getAccountNumber()+"\n"+t.getType()+"\n"+t.getTimeStamp()+"\n"+t.getAmount()+"\n"+t.getNote());
        });
    }

    private static void listAccount(Scanner sc, BankService bankService) {
        bankService.AccountsList().forEach(a-> {
            System.out.println("A/c Number : "+a.getAccountNumber()+"\n"+"Account Type : "+a.getAccountType()+"\n"+"Customer Id : "+a.getCustomerId()+"\n"+"Balance : "+a.getBalance());
        });
    }

    private static void searchAccount(Scanner sc,BankService bankService) {
        System.out.println("Account Number");
        String accountNumber = sc.nextLine().trim();
        bankService.SearchAccountByAccountNumber(accountNumber);

    }
}
