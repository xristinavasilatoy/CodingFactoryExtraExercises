package gr.aueb.cf.codingfactoryextraexercises.ch18.NewBankApp.service;

import gr.aueb.cf.codingfactoryextraexercises.ch18.NewBankApp.DTO.AccountDepositDTO;
import gr.aueb.cf.codingfactoryextraexercises.ch18.NewBankApp.DTO.AccountInformOnly;
import gr.aueb.cf.codingfactoryextraexercises.ch18.NewBankApp.DTO.AccountNewDTO;
import gr.aueb.cf.codingfactoryextraexercises.ch18.NewBankApp.DTO.AcocuntWithdrawDTO;
import gr.aueb.cf.codingfactoryextraexercises.ch18.NewBankApp.core.Exceptions.AccountNotFound;
import gr.aueb.cf.codingfactoryextraexercises.ch18.NewBankApp.core.Exceptions.InsufficientBalance;
import gr.aueb.cf.codingfactoryextraexercises.ch18.NewBankApp.core.Exceptions.NotValidAmount;

import java.math.BigDecimal;
import java.util.List;

public interface IAccountService {

    public AccountInformOnly newAccount(AccountNewDTO newDTO) throws NotValidAmount;

//    public BigDecimal add (String IBAN, BigDecimal amount) throws NotValidAmount, AccountNotFound;

    public BigDecimal add (AccountDepositDTO depositDTO) throws NotValidAmount, AccountNotFound;

//    public BigDecimal minus (String IBAN, BigDecimal amount) throws NotValidAmount, AccountNotFound, InsufficientBalance;

    public BigDecimal minus (AcocuntWithdrawDTO withdrawDTO) throws NotValidAmount, AccountNotFound, InsufficientBalance;

    public List<AccountInformOnly> allAccount();
}
