package com.solvd.uber.mybatis;

import org.apache.ibatis.io.Resources;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;

import java.io.Reader;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public final class MyBatisUtil {

    public enum DBMS {
        MYSQL, POSTGRES, H2, ORACLE, SQLSERVER;
        static DBMS parse(String v) {
            if (v == null || v.isBlank()) return MYSQL;
            try { return DBMS.valueOf(v.trim().toUpperCase(Locale.ROOT)); }
            catch (Exception e) { return MYSQL; }
        }
    }

    private static final Map<DBMS, String> RESOURCES = Map.of(
            DBMS.MYSQL, "mybatis/mybatis-config.xml",
            DBMS.POSTGRES, "mybatis/postgres-config.xml",
            DBMS.H2, "mybatis/h2-config.xml",
            DBMS.ORACLE, "mybatis/oracle-config.xml",
            DBMS.SQLSERVER, "mybatis/sqlserver-config.xml"
    );

    private static final Map<DBMS, SqlSessionFactory> REGISTRY = new ConcurrentHashMap<>();
    private static volatile DBMS CURRENT = DBMS.parse(
            System.getProperty("UBER_DB", System.getenv("UBER_DB"))
    );

    private MyBatisUtil() {}

    public static void select(DBMS vendor) {
        CURRENT = vendor;
        REGISTRY.computeIfAbsent(CURRENT, MyBatisUtil::buildFactory);
    }

    public static void select(String vendor) {
        select(DBMS.parse(vendor));
    }

    public static DBMS currentVendor() {
        return CURRENT;
    }

    public static SqlSession openSession() {
        return factory().openSession(true);
    }

    public static SqlSession openSession(boolean autoCommit) {
        return factory().openSession(autoCommit);
    }

    private static SqlSessionFactory factory() {
        return REGISTRY.computeIfAbsent(CURRENT, MyBatisUtil::buildFactory);
    }

    private static SqlSessionFactory buildFactory(DBMS v) {
        String primary = RESOURCES.getOrDefault(v, RESOURCES.get(DBMS.MYSQL));
        try (Reader r = Resources.getResourceAsReader(primary)) {
            return new SqlSessionFactoryBuilder().build(r);
        } catch (Exception e) {
            if (v != DBMS.MYSQL) {
                try (Reader r = Resources.getResourceAsReader(RESOURCES.get(DBMS.MYSQL))) {
                    return new SqlSessionFactoryBuilder().build(r);
                } catch (Exception ignored) {}
            }
            throw new RuntimeException("Failed to init MyBatis SqlSessionFactory", e);
        }
    }
}
