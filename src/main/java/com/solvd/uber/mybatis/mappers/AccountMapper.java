
package com.solvd.uber.mybatis.mappers;

import com.solvd.uber.models.Account;
import java.util.List;

public interface AccountMapper {
    Account selectById(long id);
    List<Account> selectAll();
    void insert(Account a);
    void update(Account a);
    void delete(long id);

    Account selectByPersonId(long personId);
}
