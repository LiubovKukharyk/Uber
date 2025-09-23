package com.solvd.uber.services;

import com.solvd.uber.dao.IAccountDAO;
import com.solvd.uber.dao.IBaseDAO;
import com.solvd.uber.exceptions.AccountNotFoundException;
import com.solvd.uber.exceptions.DataAccessException;
import com.solvd.uber.exceptions.PersonNotFoundException;
import com.solvd.uber.exceptions.ValidationException;
import com.solvd.uber.models.Account;
import com.solvd.uber.models.Person;

import java.time.LocalDateTime;
import java.util.Objects;

public class PersonAccountService {

    private final IBaseDAO<Person> personDAO;
    private final IAccountDAO<Account> accountDAO;

    public PersonAccountService(IBaseDAO<Person> personDAO, IAccountDAO<Account> accountDAO) {
        this.personDAO = Objects.requireNonNull(personDAO);
        this.accountDAO = Objects.requireNonNull(accountDAO);
    }

    public Account createBusinessAccount(long personId, String company)
            throws ValidationException, PersonNotFoundException, DataAccessException {
        if (personId <= 0) throw new ValidationException("personId must be > 0");
        if (company == null || company.isBlank()) throw new ValidationException("company is required");
        try {
            Person p = personDAO.getById(personId);
            if (p == null) throw new PersonNotFoundException(personId);
            Account acc = new Account();
            acc.setPerson(p);
            acc.setBusiness(true);
            acc.setCompanyName(company.trim());
            acc.setCreatedAt(LocalDateTime.now());
            accountDAO.insert(acc);
            return acc;
        } catch (RuntimeException e) {
            throw new DataAccessException("Failed to create business account for personId=" + personId, e);
        }
    }

    public Account switchAccountType(long accountId, boolean business, String companyNameIfBusiness)
            throws ValidationException, AccountNotFoundException, DataAccessException {
        if (accountId <= 0) throw new ValidationException("accountId must be > 0");
        if (business && (companyNameIfBusiness == null || companyNameIfBusiness.isBlank()))
            throw new ValidationException("company name is required for business account");
        try {
            Account acc = accountDAO.getById(accountId);
            if (acc == null) throw new AccountNotFoundException(accountId);
            acc.setBusiness(business);
            acc.setCompanyName(business ? companyNameIfBusiness.trim() : null);
            accountDAO.update(acc);
            return acc;
        } catch (RuntimeException e) {
            throw new DataAccessException("Failed to switch account type for accountId=" + accountId, e);
        }
    }

    public Account getAccountByPerson(long personId)
            throws ValidationException, DataAccessException {
        if (personId <= 0) throw new ValidationException("personId must be > 0");
        try {
            return accountDAO.getByPersonId(personId);
        } catch (RuntimeException e) {
            throw new DataAccessException("Failed to load account by personId=" + personId, e);
        }
    }
}
