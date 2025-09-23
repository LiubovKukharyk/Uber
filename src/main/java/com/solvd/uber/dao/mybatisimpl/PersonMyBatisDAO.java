
package com.solvd.uber.dao.mybatisimpl;

import com.solvd.uber.dao.IBaseDAO;
import com.solvd.uber.models.Person;
import com.solvd.uber.mybatis.MyBatisUtil;
import com.solvd.uber.mybatis.mappers.PersonMapper;
import org.apache.ibatis.session.SqlSession;

import java.util.List;

public class PersonMyBatisDAO implements IBaseDAO<Person> {
    @Override public Person getById(long id) {
        try (SqlSession s = MyBatisUtil.openSession()) {
            return s.getMapper(PersonMapper.class).selectById(id);
        }
    }
    @Override public List<Person> getAll() {
        try (SqlSession s = MyBatisUtil.openSession()) {
            return s.getMapper(PersonMapper.class).selectAll();
        }
    }
    @Override public void insert(Person entity) {
        try (SqlSession s = MyBatisUtil.openSession()) {
            s.getMapper(PersonMapper.class).insert(entity);
        }
    }
    @Override public void update(Person entity) {
        try (SqlSession s = MyBatisUtil.openSession()) {
            s.getMapper(PersonMapper.class).update(entity);
        }
    }
    @Override public void delete(long id) {
        try (SqlSession s = MyBatisUtil.openSession()) {
            s.getMapper(PersonMapper.class).delete(id);
        }
    }
}
