package Demo_App;
import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Properties;
import java.io.InputStream;
import java.io.FileNotFoundException;

public class DBConnection {

    public static Connection getConnection() throws Exception {
        Properties props = new Properties();

        // Lấy file db.properties từ classpath
        InputStream input = DBConnection.class
                .getClassLoader()
                .getResourceAsStream("db.properties");

        if (input == null) {
            throw new FileNotFoundException("Cannot find db.properties");
        }

        props.load(input);

        String url = props.getProperty("db.url");
        String user = props.getProperty("db.username");
        String pass = props.getProperty("db.password");

        // Nạp driver SQL Server
        Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");

        // Trả về kết nối
        return DriverManager.getConnection(url, user, pass);
    }
}



