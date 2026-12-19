package gr.aueb.cf.codingfactoryextraexercises.ch18.NewBankApp.DAO;

import gr.aueb.cf.codingfactoryextraexercises.ch18.NewBankApp.Model.Account;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class AccountDAOImpl implements IAccountDAO{

    List<Account> accounts = new ArrayList<>();

    private int indexOfAccounts(List<Account> accounts, Account account) {
        int index = accounts.indexOf(account);
        return index;
    }


    @Override
    public void saveOrUpdate(Account account) {
        int index = accounts.indexOf(account);

        if (index < 0) {
            accounts.add(account);
        } else {
            accounts.set(index, account);
        }
    }

    @Override
    public void remove (Account account) {
            accounts.remove(account);
    }

    @Override
    public Optional<Account> searchByIBAN (String IBAN) {
        for (Account s : accounts){
            if (s.getIBAN().equals(IBAN)) {
                return Optional.of(s);
            }
        }
        return Optional.empty();
    }

    @Override
    public List<Account> findAllAccounts() {
        List<Account> find = new ArrayList<>();
        for (Account f : accounts) {
            find.add(f);
        }
        return find;
    }

    @Override
    public boolean isExisting(Account account) {
        return (accounts.indexOf(account) >= 0);

        }
    }

