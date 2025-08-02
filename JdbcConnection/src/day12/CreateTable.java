package day12;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class CreateTable {
public static void main(String[] args) throws SQLException {
	String url="jdbc:mysql://localhost:3306/wiprodatabase?user=root&password=12345";
	
	String query="create table if not exists employeetable(id int,name VARCHAR(100),emailid VARCHAR(100),mobileno BIGINT(10))";
	
	try {
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con=DriverManager.getConnection(url);
		PreparedStatement ps=con.prepareStatement(query);
		ps.execute();
		System.out.println("table created");
		
	} catch (ClassNotFoundException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	
}
}
