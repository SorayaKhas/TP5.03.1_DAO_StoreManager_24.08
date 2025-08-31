package org.example.daos;

import lombok.extern.slf4j.Slf4j;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;


public class DatabaseConnection {
    private static final String URL = "jdbc:mysql://localhost:3306/your_database";
    private static final String USER = "root";
    private static final String PASSWORD = "";
    private static final Logger log = LogManager.getLogger(DatabaseConnection.class);

    public static Statement getInstance() {
    }

    public class DatabaseConnection {

        private static final Logger log = LoggerFactory.getLogger(DatabaseConnection.class);
        private static DatabaseConnection instance;
        private static Connection connection;

        public static Connection getConnection() throws SQLException {
            try {
                Class.forName("com.mysql.cj.jdbc.Driver");
                return DriverManager.getConnection(URL, USER, PASSWORD);
            } catch (ClassNotFoundException e) {
                throw new SQLException("MySQL Driver not found", e);
            }
        }

        public static org.example.daos.DatabaseConnection getInstance() {
            if (instance == null) {
                instance = new org.example.daos.DatabaseConnection();
            }
            log.warn("Already connected to database");
            return instance;
        }

        public static void testConnection() {
            try (Connection conn = getConnection()) {
                System.out.println("Connexion à MySQL réussie !");
            } catch (SQLException e) {
                System.out.println("Erreur de connexion: " + e.getMessage());
            }
        }
    }
}

//public class DatabaseFileConnexion {
//    private static DatabaseFileConnexion instance;
//
//    private static Connection connection;
//    private static Server webServer;
//
//    private DatabaseFileConnexion() {
//        try {
//            // ONLY WITH H2 DATABASE Start H2 web console only once
//            if (webServer == null) {
//                webServer = Server.createWebServer("-webAllowOthers").start();
//                log.info("H2 Web console started at: {}", webServer.getURL());
//            }
//            // Connect to embedded H2 database
//            connection = DriverManager.getConnection(DatabaseProperties.DATABASE_URL, DatabaseProperties.DATABASE_USER, DatabaseProperties.DATABASE_PASSWORD);
//            log.info("✅ Connected to H2 database!");
//        } catch (Exception e) {
//            e.printStackTrace();
//            log.error("❌ Database connection failed!", e);
//            throw new RuntimeException("Failed to connect to H2", e);
//        }
//    }
//
//
//    public static DatabaseFileConnexion getInstance()  {
//        if (instance == null) {
//            instance = new DatabaseFileConnexion();
//        }
//        log.warn("Already connected to database");
//        return instance;
//    }
//
//    public Connection getConnection() {
//        return connection;
//    }
//    public static void closeConnection() {
//        if (connection != null) {
//            try {
//                connection.close();
//                System.out.println("🔒 H2 connection closed.");
//                connection = null;
//            } catch (SQLException e) {
//                System.err.println("❌ Error closing connection.");
//                throw new RuntimeException(e);
//            }
//        }
//    }


