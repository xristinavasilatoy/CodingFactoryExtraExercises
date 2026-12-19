package gr.aueb.cf.codingfactoryextraexercises.ch18.NewBankApp.core.Mapper;

import gr.aueb.cf.codingfactoryextraexercises.ch18.NewBankApp.DTO.AccountInformOnly;
import gr.aueb.cf.codingfactoryextraexercises.ch18.NewBankApp.DTO.AccountNewDTO;
import gr.aueb.cf.codingfactoryextraexercises.ch18.NewBankApp.Model.Account;

public class Mapper {

    private Mapper(){

    }

    public static Account fromDTOtoAccount (AccountNewDTO newDTO) {
        Account accountfromdto = new Account(newDTO.IBAN(), newDTO.balance());
        return accountfromdto;
    }

    public static AccountInformOnly fromAccountToDTO (Account account){
        return new AccountInformOnly(account.getIBAN(), account.getBalance());
    }

}
