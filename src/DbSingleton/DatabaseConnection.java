package DbSingleton;

import javax.xml.crypto.Data;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {
    private static Connection conn;
    private static DatabaseConnection instance;
    public static DatabaseConnection getInstance(){
        if(instance == null){
            init();
            instance = new DatabaseConnection();
        }
        return instance;
    }
    private DatabaseConnection(){};
    public static void init(){
        if(conn==null){
            try {
                Class.forName("org.postgresql.Driver");
                String url = "jdbc:postgresql://localhost:5432/a01_a1";
                String user = "postgres";
                String password = "04182022";
                conn = DriverManager.getConnection(url,user,password);
            } catch (ClassNotFoundException e) {
                throw new RuntimeException(e);
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }
    }


}
