package day13;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class DeleteDataFromBookings {
	public static void main(String[] args) throws SQLException {
		String url = "jdbc:mysql://localhost:3306/wiprodatabase?user=root&password=12345";

		String delete = "delete from ticketbooking where booking_id=2";
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");

			Connection con = DriverManager.getConnection(url);
			PreparedStatement ps = con.prepareStatement(delete);

			int result = ps.executeUpdate();
			System.out.println(result);
			System.out.println("data deleted based on id");

		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}
}
