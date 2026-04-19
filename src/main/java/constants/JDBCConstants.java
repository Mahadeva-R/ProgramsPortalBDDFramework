package constants;

public class JDBCConstants {

    public static String DRIVER_CLASS = "com.mysql.cj.jdbc.Driver";
    public static String DB_CONNECTION_URL = "jdbc:mysql://EPINHYDW0087:3306/Programs";
    public static String USER = "qa";
    public static String PASSWORD = "qa123";
    public static String SQL_QUERY = "SELECT * FROM participants WHERE lower(email)='Mahadev123@gmail.com';";

}