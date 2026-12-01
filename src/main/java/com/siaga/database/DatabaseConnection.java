package com.siaga.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {
    private static final String DB_URL = "jdbc:sqlite:database/siaga.db";
    private static Connection instance;

    private DatabaseConnection() {}

    public static synchronized Connection getConnection() throws SQLException {
        if (instance == null || instance.isClosed()) {
            try {
                Class.forName("org.sqlite.JDBC");
            } catch (ClassNotFoundException e) {
                throw new SQLException("SQLite JDBC driver tidak ditemukan", e);
            }
            instance = DriverManager.getConnection(DB_URL);
            instance.createStatement().execute("PRAGMA foreign_keys = ON");
        }
        return instance;
    }

    public static synchronized void close() {
        try {
            if (instance != null && !instance.isClosed()) instance.close();
        } catch (SQLException ignored) {}
    }
}