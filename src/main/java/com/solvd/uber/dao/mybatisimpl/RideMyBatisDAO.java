
package com.solvd.uber.dao.mybatisimpl;

import com.solvd.uber.dao.IRideDAO;
import com.solvd.uber.models.Ride;
import com.solvd.uber.mybatis.MyBatisUtil;
import com.solvd.uber.mybatis.mappers.RideMapper;
import org.apache.ibatis.session.SqlSession;

import java.util.List;

public class RideMyBatisDAO implements IRideDAO<Ride> {
    @Override public Ride getById(long id) {
        try (SqlSession s = MyBatisUtil.openSession()) {
            return s.getMapper(RideMapper.class).selectById(id);
        }
    }
    @Override public List<Ride> getAll() {
        try (SqlSession s = MyBatisUtil.openSession()) {
            return s.getMapper(RideMapper.class).selectAll();
        }
    }
    @Override public void insert(Ride entity) {
        try (SqlSession s = MyBatisUtil.openSession()) {
            s.getMapper(RideMapper.class).insert(entity);
        }
    }
    @Override public void update(Ride entity) {
        try (SqlSession s = MyBatisUtil.openSession()) {
            s.getMapper(RideMapper.class).update(entity);
        }
    }
    @Override public void delete(long id) {
        try (SqlSession s = MyBatisUtil.openSession()) {
            s.getMapper(RideMapper.class).delete(id);
        }
    }
    @Override public List<Ride> getByPassengerId(long passengerId) {
        try (SqlSession s = MyBatisUtil.openSession()) {
            return s.getMapper(RideMapper.class).selectByPassengerId(passengerId);
        }
    }
    @Override public List<Ride> getByDriverId(long driverPersonId) {
        try (SqlSession s = MyBatisUtil.openSession()) {
            return s.getMapper(RideMapper.class).selectByDriverId(driverPersonId);
        }
    }
    @Override public void acceptRide(long rideId, long driverPersonId) {
        try (SqlSession s = MyBatisUtil.openSession()) {
            s.getMapper(RideMapper.class).acceptRide(rideId, driverPersonId);
        }
    }
    @Override public void completeRide(long rideId) {
        try (SqlSession s = MyBatisUtil.openSession()) {
            s.getMapper(RideMapper.class).completeRide(rideId);
        }
    }
}
