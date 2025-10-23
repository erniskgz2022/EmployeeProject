package java19.config;

import java.sql.Connection;
import java.sql.DriverManager;

public class DataBaseConfig {
    public static Connection getConnection() {
        Connection connection = null;
        try {
            connection =  DriverManager.getConnection("jdbc:postgresql://localhost:5432/postgres","postgres","1234");
            System.out.println("Connected to database successfully");
        }catch(Exception e){
            System.out.println(e.getMessage());
        }
        return connection;
    }
}
