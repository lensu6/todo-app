package TodoApp.src.service;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

//DBに接続するためのクラス
public class DbConnection {
    private static final String DRIVER = "com.mysql.cj.jdbc.Driver";
    private static final String URL = "jdbc:mysql://localhost:3306/practice";
    private static final String USERS = System.getenv("MYSQL_USER");
    private static final String PASSWORD = System.getenv("MYSQL_PASSWORD");

    public static Connection open() throws SQLException, ClassNotFoundException {
        Class.forName(DRIVER);
        return DriverManager.getConnection(URL, USERS, PASSWORD);
    }
}
