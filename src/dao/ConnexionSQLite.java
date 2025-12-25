package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnexionSQLite {
	private static final String url = "jdbc:sqlite:data/gestion_borne.db";
	
	public static  Connection getConnection() {
		try{
			
			return DriverManager.getConnection(url);
			
		} catch (SQLException e) {
			
            System.out.println(e.getMessage());
            return null;
            
        }
	}
	
	
}
