package jdbcconnectivity;

import java.sql.Connection;
import java.sql.DriverManager;

import org.apache.logging.log4j.Logger;

import constants.JDBCConstants;
import exceptions.DataBaseConnectionFailedException;

public class JdbcConnectionInstance {

    static Connection connection = null;

    private JdbcConnectionInstance() {
    }

    public static Connection getDBConnection() throws DataBaseConnectionFailedException {
        Logger log = logger.LoggerInstances.getLoggerInstance();
        try {
            if (connection == null) {
                Class.forName(JDBCConstants.DRIVER_CLASS);
                connection = DriverManager.getConnection(JDBCConstants.DB_CONNECTION_URL, JDBCConstants.USER, JDBCConstants.PASSWORD);
                if (!(connection.isClosed())) {
                    log.info("Verifying the JDBC connection");
                    log.info("Successfully connected to Database");
                } else {
                    log.error("Not Connected to DataBase");
                }
            }
        } catch (Exception e) {
            throw new DataBaseConnectionFailedException("Failed to create database connection");
        }
        return connection;
    }
}
