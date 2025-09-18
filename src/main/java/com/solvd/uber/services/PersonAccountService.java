
package com.solvd.uber.services;

import com.solvd.uber.dao.IAccountDAO;
import com.solvd.uber.dao.IBaseDAO;
import com.solvd.uber.models.Account;
import com.solvd.uber.models.Person;

import java.time.LocalDateTime;
import java.util.Objects;

public class PersonAccountService {

    private final IBaseDAO<Person> personDAO;
    private final IAccountDAO accountDAO;

    public PersonAccountService(IBaseDAO<Person> personDAO, IAccountDAO accountDAO) {
        this.personDAO = Objects.requireNonNull(personDAO);
        this.accountDAO = Objects.requireNonNull(accountDAO);
    }

    public Account createBusinessAccount(long personId, String company) {
        Person p = personDAO.getById(personId);
        if (p == null) throw new IllegalArgumentException("Person not found: " + personId);

        Account acc = new Account();
        acc.setPerson(p);
        acc.setBusiness(true);
        acc.setCompanyName(company);
        acc.setCreatedAt(LocalDateTime.now());

        accountDAO.insert(acc);
        return acc;
    }

    public Account switchAccountType(long accountId, boolean business, String companyNameIfBusiness) {
        Account acc = (Account) accountDAO.getById(accountId);
        if (acc == null) throw new IllegalArgumentException("Account not found: " + accountId);

        acc.setBusiness(business);
        acc.setCompanyName(business ? companyNameIfBusiness : null);
        accountDAO.update(acc);
        return acc;
    }

    public Account getAccountByPerson(long personId) {
        return accountDAO.getByPersonId(personId);
    }
}
