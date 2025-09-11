package com.mycompany.pos_ittla.POSBackend.src.com.miempresa.posbackend.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnectionManager {

    //private static String URL = "jdbc:sqlserver://localhost:1433;databaseName=POS";
    //private static String USER = "sa";
    //private static String PASS = "1234";
    
    public static Connection getConnection() throws SQLException {
        String url = "jdbc:sqlserver://" + DBConfig.HOST + ":" + DBConfig.PORT + ";databaseName=" + DBConfig.DATABASE + ";encrypt=true;trustServerCertificate=true";
        return DriverManager.getConnection(url, DBConfig.USER, DBConfig.PASSWORD);
    }
}
