package SingletonTest;

import DbSingleton.DatabaseConnection;

import java.sql.Connection;

public class ServiceFive {
    private DatabaseConnection conn ;

    public void useDb(){
        conn = DatabaseConnection.getInstance();
        System.out.println(conn.hashCode());
    }
}
