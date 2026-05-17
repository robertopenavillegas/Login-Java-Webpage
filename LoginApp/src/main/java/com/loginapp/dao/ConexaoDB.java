package com.loginapp.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexaoDB {
    private static final String URL    = "jdbc:mysql://localhost:3306/loginapp?useSSL=false&serverTimezone=UTC";
    private static final String USUARIO = "roberto2235";   
    private static final String SENHA   = "roberto2235"; 

    public static Connection getConexao() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(URL, USUARIO, SENHA);
        } catch (ClassNotFoundException e) {
            throw new SQLException("Driver MySQL não encontrado.", e);
        }
    }
}