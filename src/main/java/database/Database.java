package database;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import lombok.Getter;
import uebkiBot.Config;

public class Database {

    @Getter
    private static HikariDataSource dataSource;

    public static void connect() {
        HikariConfig config = new HikariConfig();

        config.setJdbcUrl(Config.getDatabaseUrl());
        config.setUsername(Config.getDatabaseUser());
        config.setPassword(Config.getDatabasePassword());
        config.addDataSourceProperty("cachePrepStmts", "true");
        config.addDataSourceProperty("prepStmtCacheSize", "250");
        config.addDataSourceProperty("prepStmtCacheSqlLimit", "2048");

        dataSource = new HikariDataSource(config);
        System.out.println("Database connected!");
    }

    public static void close() {
        if (dataSource != null) {
            dataSource.close();
        }
    }
}
