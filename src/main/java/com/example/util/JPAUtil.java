package com.example.util;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import java.util.HashMap;
import java.util.Map;

public class JPAUtil {

    // Lazily-initialized to avoid static initializer failures impacting webapp
    // startup
    private static volatile EntityManagerFactory emf;

    private static EntityManagerFactory buildEntityManagerFactory() {
        try {
            Map<String, Object> props = new HashMap<>();

            // Allow overrides from system properties first, then environment variables
            String jdbcUrl = System.getProperty("javax.persistence.jdbc.url");
            if (jdbcUrl == null)
                jdbcUrl = System.getenv("JDBC_URL");
            if (jdbcUrl != null)
                props.put("javax.persistence.jdbc.url", jdbcUrl);

            String jdbcUser = System.getProperty("javax.persistence.jdbc.user");
            if (jdbcUser == null)
                jdbcUser = System.getenv("JDBC_USER");
            if (jdbcUser != null)
                props.put("javax.persistence.jdbc.user", jdbcUser);

            String jdbcPass = System.getProperty("javax.persistence.jdbc.password");
            if (jdbcPass == null)
                jdbcPass = System.getenv("JDBC_PASSWORD");
            if (jdbcPass != null)
                props.put("javax.persistence.jdbc.password", jdbcPass);

            String jdbcDriver = System.getProperty("javax.persistence.jdbc.driver");
            if (jdbcDriver == null)
                jdbcDriver = System.getenv("JDBC_DRIVER");
            if (jdbcDriver != null)
                props.put("javax.persistence.jdbc.driver", jdbcDriver);

            String ddl = System.getProperty("hibernate.hbm2ddl.auto");
            if (ddl == null)
                ddl = System.getenv("HIBERNATE_HBM2DDL_AUTO");
            if (ddl != null)
                props.put("hibernate.hbm2ddl.auto", ddl);

            String dialect = System.getProperty("hibernate.dialect");
            if (dialect == null)
                dialect = System.getenv("HIBERNATE_DIALECT");
            if (dialect != null)
                props.put("hibernate.dialect", dialect);

            if (!props.isEmpty()) {
                System.out.println("JPA overrides: " + props);
                return Persistence.createEntityManagerFactory("EmployeePU", props);
            }

            return Persistence.createEntityManagerFactory("EmployeePU");
        } catch (Exception ex) {
            // Fail fast with helpful message and full stack for easier debugging
            System.err.println("Failed to create EntityManagerFactory: " + ex.getMessage());
            ex.printStackTrace(System.err);
            throw ex;
        }
    }

    private static EntityManagerFactory getEntityManagerFactory() {
        if (emf == null) {
            synchronized (JPAUtil.class) {
                if (emf == null) {
                    emf = buildEntityManagerFactory();
                }
            }
        }
        return emf;
    }

    public static EntityManager createEntityManager() {
        return getEntityManagerFactory().createEntityManager();
    }

    public static void close() {
        emf.close();
    }
}
