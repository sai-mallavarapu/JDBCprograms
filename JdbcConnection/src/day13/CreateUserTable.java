package day13;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class CreateUserTable {
	public static void main(String[] args) {
		String url = "jdbc:mysql://localhost:3306/wiprodatabase?user=root&password=12345";
		String create = "create table if not exists user(userid int auto_increment primary key,name varchar(100),email varchar(100),mobileno bigint(10))";
		String insert = "insert into user(name,email,mobileno)values(?,?,?)";
		String select = "select* from user";
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");

			try (Connection con = DriverManager.getConnection(url);
					PreparedStatement ps = con.prepareStatement(create)) {
				ps.execute();
				System.out.println("table created");
			}
			try (Connection con = DriverManager.getConnection(url);
					PreparedStatement ps = con.prepareStatement(insert)) {
				ps.setString(1, "sai");
				ps.setString(2, "sai@gmail.com");
				ps.setLong(3, 9812345678L);
				int result = ps.executeUpdate();
				System.out.println(result);

			}
			try (Connection con = DriverManager.getConnection(url);
					PreparedStatement ps = con.prepareStatement(select)) {
				ResultSet rs = ps.executeQuery();
				while (rs.next()) {
					int id = rs.getInt("userid");
					System.out.println(id);
					String name = rs.getString("name");
					System.out.println(name);
					String email = rs.getString("email");
					System.out.println(email);
					Long mobileno = rs.getLong("mobileno");
					System.out.println(mobileno);
					System.out.println("--------------------------------------");

				}
			}

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}
}
