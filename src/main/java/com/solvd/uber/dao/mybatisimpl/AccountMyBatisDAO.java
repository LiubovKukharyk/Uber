
package com.solvd.uber.dao.mybatisimpl;

import com.solvd.uber.dao.IAccountDAO;
import com.solvd.uber.models.Account;
import com.solvd.uber.mybatis.MyBatisUtil;
import com.solvd.uber.mybatis.mappers.AccountMapper;
import org.apache.ibatis.session.SqlSession;

import java.util.List;

public class AccountMyBatisDAO implements IAccountDAO {
    @Override public Account getById(long id) {
        try (SqlSession s = MyBatisUtil.openSession()) {
            return s.getMapper(AccountMapper.class).selectById(id);
        }
    }
    @Override public List<Account> getAll() {
        try (SqlSession s = MyBatisUtil.openSession()) {
            return s.getMapper(AccountMapper.class).selectAll();
        }
    }
    @Override public void insert(Account entity) {
        try (SqlSession s = MyBatisUtil.openSession()) {
            s.getMapper(AccountMapper.class).insert(entity);
        }
    }
    @Override public void update(Account entity) {
        try (SqlSession s = MyBatisUtil.openSession()) {
            s.getMapper(AccountMapper.class).update(entity);
        }
    }
    @Override public void delete(long id) {
        try (SqlSession s = MyBatisUtil.openSession()) {
            s.getMapper(AccountMapper.class).delete(id);
        }
    }
    @Override public Account getByPersonId(long personId) {
        try (SqlSession s = MyBatisUtil.openSession()) {
            return s.getMapper(AccountMapper.class).selectByPersonId(personId);
        }
    }
	@Override
	public void insert(Object entity) {
		// TODO Auto-generated method stub
		
	}
	@Override
	public void update(Object entity) {
		// TODO Auto-generated method stub
		
	}
}
