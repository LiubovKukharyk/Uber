
package com.solvd.uber.mybatis;

import org.apache.ibatis.io.Resources;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;
import org.apache.ibatis.session.SqlSession;

import java.io.Reader;

public final class MyBatisUtil {
    private static SqlSessionFactory sqlSessionFactory;

    static {
        try {
            Reader reader = Resources.getResourceAsReader("mybatis/mybatis-config.xml");
            sqlSessionFactory = new SqlSessionFactoryBuilder().build(reader);
        } catch (Exception e) {
            throw new RuntimeException("Failed to init MyBatis SqlSessionFactory", e);
        }
    }

    private MyBatisUtil() {}

    public static SqlSession openSession() {
        return sqlSessionFactory.openSession(true); // автокоммит
    }
}
