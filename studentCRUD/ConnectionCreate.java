package studentCRUD;

import java.sql.*;

public class ConnectionCreate {
	
	static Connection con;
	
	public static Connection createConnection() throws Exception {
		
		Class.forName("com.mysql.cj.jdbc.Driver");
		con = DriverManager.getConnection("jdbc:mysql://localhost:3306/students","root","K@nik01yadav");
		
		if(con == null) {
			System.out.println("FAILED TO CONNECT");
		}
		else {
			System.out.println("SUCESSFULLY CONNECTED");
		}
		
		return con;
	}

}
