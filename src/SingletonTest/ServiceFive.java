package SingletonTest;

import DbSingleton.DatabaseConnection;

import java.sql.Connection;

public class ServiceFive {
    public void useDb(){
        Connection conn = DatabaseConnection.getInstance();
        System.out.println(conn.hashCode());
    }
}
