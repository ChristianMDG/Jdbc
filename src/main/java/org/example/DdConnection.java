package org.example;

import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Properties;

public class DdConnection {
    private Connection connection;

    public DdConnection() {
    try {
        Properties props = new Properties();
        InputStream input = DdConnection.class.getClassLoader().getResourceAsStream("db.properties");

        props.load(input);
        String url = props.getProperty("db.url");
        String user = props.getProperty("db.username");
        String password = props.getProperty("db.password");

        connection = DriverManager.getConnection(url, user, password);
        System.out.println("Connected to database successfully");
    }catch (Exception e) {
        e.printStackTrace();
    }
}
public Connection getConnection() {
        return connection;
}

    public void closeConnection() {
        if (connection != null) {
            try {
                connection.close();
                System.out.println("Connexion fermée !");
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

}
