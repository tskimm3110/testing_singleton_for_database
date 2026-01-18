package SingletonTest;

import DbSingleton.DatabaseConnection;

import java.sql.Connection;

public class ServiceThree {
    public void useDb(){
        Connection conn = DatabaseConnection.getInstance();
        System.out.println(conn.hashCode());    }
}
