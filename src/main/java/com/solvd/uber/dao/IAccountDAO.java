package com.solvd.uber.dao;

import com.solvd.uber.models.Account;

public interface IAccountDAO<T extends Account> extends IBaseDAO<T> {
    T getByPersonId(long personId);

	void insert(Account entity);

	void update(Account entity);
}
