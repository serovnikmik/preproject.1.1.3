package jm.task.core.jdbc.util;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class Util {
    private final String url;
    private final String user;
    private final String password;

    public Util() {
        Properties properties = new Properties();
        try (InputStream input = new FileInputStream("src/main/resources/sql.properties")) {
            properties.load(input);
        } catch (FileNotFoundException e) {
            System.out.println("Не удалось найти файл properties: " + e.getMessage());
        } catch (IOException e) {
            System.out.println("Не удалось загрузить файл properties: " + e.getMessage());
        }
        this.url = properties.getProperty("database.url");
        this.user = properties.getProperty("database.user");
        this.password = properties.getProperty("database.password");
    }

    public Connection getConnection() throws SQLException {
        return DriverManager.getConnection(url, user, password);
    }
}
