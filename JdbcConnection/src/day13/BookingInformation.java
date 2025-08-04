package day13;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;

public class BookingInformation {
	public static void main(String[] args) {
		String url = "jdbc:mysql://localhost:3306/wiprodatabase?user=root&password=12345";
		String select = "select *from ticketbooking";
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");

			Connection con = DriverManager.getConnection(url);
			PreparedStatement ps = con.prepareStatement(select);
			ResultSet rs = ps.executeQuery();
			while (rs.next()) {
				int id = rs.getInt("booking_id");
				System.out.println("booking_id:"+id);
				int userid = rs.getInt("user_id");
				System.out.println("user_id:"+userid);
				int showid = rs.getInt("show_id");
				System.out.println("show_id:"+showid);
				LocalDateTime datetime = rs.getTimestamp("booking_datetime").toLocalDateTime();
				System.out.println("booking_datetime:"+datetime);
				Double totalcost = rs.getDouble("totalcost");
				System.out.println("total cost of ticket :"+totalcost);
				System.out.println("------------------------------------------");
			}
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
