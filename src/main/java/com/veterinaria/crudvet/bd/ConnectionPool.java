package com.veterinaria.crudvet.bd;



import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

import javax.sql.DataSource;

public class ConnectionPool {
    private static final HikariDataSource ds;

    static {
        HikariConfig config = new HikariConfig();
        config.setJdbcUrl("jdbc:mysql://localhost:3306/vet");
        config.setUsername("root");
        config.setPassword("");
        config.setMaximumPoolSize(5);
        config.setMinimumIdle(1);
        config.setPoolName("VetPool");
        ds = new HikariDataSource(config);
    }

    private ConnectionPool() {
    }

    public static DataSource getDataSource() {
        return ds;
    }
}