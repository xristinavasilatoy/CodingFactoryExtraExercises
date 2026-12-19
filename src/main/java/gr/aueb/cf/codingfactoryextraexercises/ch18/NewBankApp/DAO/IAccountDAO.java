package gr.aueb.cf.codingfactoryextraexercises.ch18.NewBankApp.DAO;

import gr.aueb.cf.codingfactoryextraexercises.ch18.NewBankApp.Model.Account;

import java.util.List;
import java.util.Optional;

public interface IAccountDAO {

    public void saveOrUpdate(Account account);

    public void remove (Account account);

    public Optional<Account> searchByIBAN (String IBAN);

    public List<Account> findAllAccounts();

    public boolean isExisting(Account account);
}
