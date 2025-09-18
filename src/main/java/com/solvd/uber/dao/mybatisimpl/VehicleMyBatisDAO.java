
package com.solvd.uber.dao.mybatisimpl;

import com.solvd.uber.dao.IVehicleDAO;
import com.solvd.uber.models.Vehicle;
import com.solvd.uber.mybatis.MyBatisUtil;
import com.solvd.uber.mybatis.mappers.VehicleMapper;
import org.apache.ibatis.session.SqlSession;

import java.util.List;

public class VehicleMyBatisDAO implements IVehicleDAO {
    public Vehicle getById(long id) {
        try (SqlSession s = MyBatisUtil.openSession()) {
            return s.getMapper(VehicleMapper.class).selectById(id);
        }
    }
    public List<Vehicle> getAll() {
        try (SqlSession s = MyBatisUtil.openSession()) {
            return s.getMapper(VehicleMapper.class).selectAll();
        }
    }
    public void insert(Vehicle v) {
        try (SqlSession s = MyBatisUtil.openSession()) {
            s.getMapper(VehicleMapper.class).insert(v);
        }
    }
    public void update(Vehicle v) {
        try (SqlSession s = MyBatisUtil.openSession()) {
            s.getMapper(VehicleMapper.class).update(v);
        }
    }
    public void delete(long id) {
        try (SqlSession s = MyBatisUtil.openSession()) {
            s.getMapper(VehicleMapper.class).delete(id);
        }
    }
    public List<Vehicle> findByOwnerId(long ownerId) {
        try (SqlSession s = MyBatisUtil.openSession()) {
            return s.getMapper(VehicleMapper.class).findByOwnerId(ownerId);
        }
    }
    public List<Vehicle> findByBrandModel(String brand, String model) {
        try (SqlSession s = MyBatisUtil.openSession()) {
            return s.getMapper(VehicleMapper.class).findByBrandModel(brand, model);
        }
    }
}
