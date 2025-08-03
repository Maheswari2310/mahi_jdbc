package projectbus;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class conn {
	private static final String url="jdbc:mysql://localhost:3306/busbook";
    private static final String	username="root";
    private static final String	password="2004";
    
			

	public static Connection getConnection() throws SQLException {
	return DriverManager.getConnection(url,username,password);
		
}}

		
	
	


