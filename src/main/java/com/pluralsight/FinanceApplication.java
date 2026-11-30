package com.pluralsight;

import com.pluralsight.finance.BankAccount;
import com.pluralsight.finance.Portfolio;
import java.math.BigDecimal;

import java.math.BigDecimal;

public class FinanceApplication {

    public static void main(String[] args) {

        Portfolio portfolio = new Portfolio();

        BankAccount account1 = new BankAccount(123, "Pam", new BigDecimal("12500"));
        BankAccount account2 = new BankAccount(456, "Gary", new BigDecimal("1500"));

        portfolio.add(account1);
        portfolio.add(account2);

        System.out.println("Total portfolio value: " + portfolio.getValue());
        System.out.println("Most valuable: " + portfolio.getMostValuable().getValue());
        System.out.println("Least valuable: " + portfolio.getLeastValuable().getValue());
    }
}