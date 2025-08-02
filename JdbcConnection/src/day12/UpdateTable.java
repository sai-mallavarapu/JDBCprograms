package day12;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class UpdateTable {
public static void main(String[] args) throws ClassNotFoundException {
	String url="jdbc:mysql://localhost:3306/wiprodatabase?user=root&password=12345";
	String update="update studentdata set name=?,email=? where id=1";
	try {
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con=DriverManager.getConnection(url);
		PreparedStatement ps=con.prepareStatement(update);
		ps.setString(1, "ramu");
		ps.setString(2, "ramu@gmail.com");
		int rs=ps.executeUpdate();
		System.out.println(rs);
	}
	catch(SQLException e) {
		System.out.println("error in connection");
	}
	
}
}
