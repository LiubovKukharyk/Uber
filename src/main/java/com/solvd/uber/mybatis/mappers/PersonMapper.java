
package com.solvd.uber.mybatis.mappers;

import com.solvd.uber.models.Person;
import java.util.List;

public interface PersonMapper {
    Person selectById(long id);
    List<Person> selectAll();
    void insert(Person p);
    void update(Person p);
    void delete(long id);
}
