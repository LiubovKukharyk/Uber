package com.solvd.uber.mybatis.mappers;

import com.solvd.uber.models.Service;
import java.util.List;

public interface ServiceMapper {
    Service selectById(long id);
    List<Service> selectAll();
    void insert(Service s);
    void update(Service s);
    void delete(long id);
}