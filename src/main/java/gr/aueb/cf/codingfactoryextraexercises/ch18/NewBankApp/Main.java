package gr.aueb.cf.codingfactoryextraexercises.ch18.NewBankApp;

import gr.aueb.cf.codingfactoryextraexercises.ch18.NewBankApp.Model.Account;

import java.math.BigDecimal;

public class Main {

    public static void main (String[] args) {
        Account account = new Account("GR123", new BigDecimal((200)));
        Account account1 = new Account("GR123", new BigDecimal(50));
        Account account2 = new Account("GR456", new BigDecimal(200));
        Account account3 = new Account();
        System.out.println(account2);

        boolean comparing = account.equals(account2);
        System.out.println(comparing);

        System.out.println(account.hashCode());
        System.out.println(account1.hashCode());
    }
}
