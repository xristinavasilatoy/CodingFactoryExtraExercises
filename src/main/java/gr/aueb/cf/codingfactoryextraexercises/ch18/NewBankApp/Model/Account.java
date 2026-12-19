package gr.aueb.cf.codingfactoryextraexercises.ch18.NewBankApp.Model;

import java.math.BigDecimal;
import java.util.Objects;

public class Account {
   private String IBAN;
   private BigDecimal balance = new BigDecimal(0);

   public Account(String IBAN, BigDecimal balance) {
       this.IBAN =IBAN;
       this.balance = balance;
   }

   public Account() {

   }

    public String getIBAN() {
        return IBAN;
    }

    public BigDecimal getBalance() {
       return balance;
    }

    public void setIBAN(String IBAN) {
       this.IBAN = IBAN;
    }

    public void setBalance(BigDecimal balance) {
       this.balance = balance;
    }

    @Override
    public String toString() {
        return "IBAN: "+ IBAN + " Balance: "+ balance;
    }

    @Override
    public boolean equals(Object o) {
        if(!(o instanceof Account account)) {
            return false;
        }
        return Objects.equals(getIBAN(), account.getIBAN());
    }
    @Override
    public int hashCode() {
        return Objects.hashCode(getIBAN());
    }


}
