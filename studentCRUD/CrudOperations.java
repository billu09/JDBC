package studentCRUD;


import java.sql.*;
import java.util.*;

public class CrudOperations {

	
	Scanner sc = new Scanner(System.in);
	
	public void getDetails(Connection con) throws SQLException {
		
		String q = "select * from studentDetails";
		Statement stmt = con.createStatement();
		
		ResultSet rs = stmt.executeQuery(q);
		
		while(rs.next()) {
			System.out.println(rs.getInt(1) + " " + rs.getString(2) + " " + rs.getString(3));
		}
		
	}

	public void addData(Connection con) throws SQLException {
		System.out.print("ENTER ROLL_NO NAME EMAIL: ");
		int id = sc.nextInt();
		sc.nextLine();
		String name = sc.nextLine();
		String email = sc.nextLine();
		String q = "insert into studentDetails(roll_no, name, email) values(?,?,?)";
		PreparedStatement pstmt = con.prepareStatement(q);
		pstmt.setInt(1, id);
		pstmt.setString(2, name);
		pstmt.setString(3, email);
		
		pstmt.executeUpdate();
		
		
	}

	public void deleteData(Connection con) throws SQLException {
		
		System.out.print("ENTER ROLL_NO YOU WANT TO DELETE: ");
		int id = sc.nextInt();
		
		String q = "delete from studentDetails where roll_no = ?";
		PreparedStatement pstmt = con.prepareStatement(q);
		
		pstmt.setInt(1, id);
		pstmt.executeUpdate();
		
	}

	public void updateData(Connection con) throws SQLException {
		
		System.out.print("ENTER ROLL_NO YOU WANT TO UPDATE: ");
		int id = sc.nextInt();
		sc.nextLine();
		String q = "update studentDetails set name=? , email=? where roll_no=?";
		System.out.print("ENTER UPDATED NAME: ");
		String name = sc.nextLine();
		System.out.println();
		System.out.print("ENTER UPDATED EMAIL: ");
		String email = sc.nextLine();
		PreparedStatement pstmt = con.prepareStatement(q);
		pstmt.setString(1, name);
		pstmt.setString(2, email);
		pstmt.setInt(3, id);
		
		pstmt.executeUpdate();
		
	}
	

}
