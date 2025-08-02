package day12;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class InsertionIntoTable {
public static void main(String[] args) throws SQLException {
	String url="jdbc:mysql://localhost:3306/wiprodatabase?user=root&password=12345";
	String insert="insert into studentdata(name,email) values(?,?)";
	try {
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con=DriverManager.getConnection(url);
		PreparedStatement ps=con.prepareStatement(insert);
		ps.setString(1, "ram");
		ps.setString(2, "ram@gmail.com");
		int rs=ps.executeUpdate();
		System.out.println(rs);
	
	} catch (ClassNotFoundException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	
}
}
