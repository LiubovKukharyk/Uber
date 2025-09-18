package com.solvd.uber.mybatis.mappers;

import com.solvd.uber.models.Promo;
import java.util.List;

public interface PromoMapper {
    Promo selectById(long id);
    List<Promo> selectAll();
    void insert(Promo p);
    void update(Promo p);
    void delete(long id);
}