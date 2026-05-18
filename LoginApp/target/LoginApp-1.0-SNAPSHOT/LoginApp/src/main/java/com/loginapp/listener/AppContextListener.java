package com.loginapp.listener;

import com.mysql.cj.jdbc.AbandonedConnectionCleanupThread;
import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;
import java.sql.Driver;
import java.sql.DriverManager;
import java.util.Enumeration;

@WebListener
public class AppContextListener implements ServletContextListener {

    @Override
    public void contextInitialized(ServletContextEvent sce) {
        System.out.println("[Listener] Aplicação iniciada.");
    }

    @Override
    public void contextDestroyed(ServletContextEvent sce) {
        System.out.println("[Listener] Encerrando aplicação...");

        // Desregistra drivers JDBC para evitar memory leak
        Enumeration<Driver> drivers = DriverManager.getDrivers();
        while (drivers.hasMoreElements()) {
            Driver driver = drivers.nextElement();
            try {
                DriverManager.deregisterDriver(driver);
                System.out.println("[Listener] Driver removido: " + driver);
            } catch (Exception e) {
                System.err.println("[Listener] Erro ao remover driver: " + e.getMessage());
            }
        }

        // Encerra thread de limpeza do MySQL
        AbandonedConnectionCleanupThread.uncheckedShutdown();
        System.out.println("[Listener] MySQL cleanup thread encerrada.");
    }
}