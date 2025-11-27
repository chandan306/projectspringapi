package com.example.ecommerce.config;

import org.springframework.beans.factory.InitializingBean;
import org.springframework.stereotype.Component;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

@Component
public class DatabaseCleanupConfig implements InitializingBean {

    private final DataSource dataSource;

    public DatabaseCleanupConfig(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    @Override
    public void afterPropertiesSet() {
        // Align database schema with current JPA model by removing legacy user_id references from orders
        try (Connection connection = dataSource.getConnection();
             Statement statement = connection.createStatement()) {
            statement.executeUpdate(
                    "ALTER TABLE IF EXISTS orders " +
                            "DROP CONSTRAINT IF EXISTS fk32ql8ubntj5uh44ph9659tiih"
            );
        } catch (SQLException ignored) {
        }

        try (Connection connection = dataSource.getConnection();
             Statement statement = connection.createStatement()) {
            statement.executeUpdate(
                    "ALTER TABLE IF EXISTS orders " +
                            "DROP COLUMN IF EXISTS user_id"
            );
        } catch (SQLException ignored) {
        }
    }
}

