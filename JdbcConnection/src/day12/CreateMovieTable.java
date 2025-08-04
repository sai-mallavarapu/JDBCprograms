package day12;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class CreateMovieTable {
	public static void main(String[] args) {
		String url = "jdbc:mysql://localhost:3306/wiprodatabase?user=root&password=12345";

		String create = "CREATE TABLE IF NOT EXISTS movie (" + "movie_id INT AUTO_INCREMENT PRIMARY KEY, "
				+ "title VARCHAR(255) NOT NULL, " + "genre VARCHAR(50) NOT NULL, " + "rating DECIMAL(3,1) NOT NULL, "
				+ "status VARCHAR(20) NOT NULL, " + "poster_image_url VARCHAR(255))";

		String insert = "INSERT INTO movie (title, genre, rating, status, poster_image_url) VALUES (?, ?, ?, ?, ?)";
		String select = "select*from movie";
		try {
			// Load the JDBC driver
			Class.forName("com.mysql.cj.jdbc.Driver");

			// Connect and create table
			try (Connection con = DriverManager.getConnection(url);
					PreparedStatement createStmt = con.prepareStatement(create)) {
				createStmt.execute(); // Use execute or executeUpdate for DDL
				System.out.println("Table created successfully.");
			}

			// Insert a movie record
			try (Connection con = DriverManager.getConnection(url);
					PreparedStatement insertStmt = con.prepareStatement(insert)) {

				insertStmt.setString(1, "RRR");
				insertStmt.setString(2, "Action");
				insertStmt.setDouble(3, 4.5);
				insertStmt.setString(4, "Hit");
				insertStmt.setString(5, "poster_url_2040.jpg");
				int rows = insertStmt.executeUpdate();
				System.out.println("Inserted " + rows + " row(s) successfully.");
			}
			try (Connection con = DriverManager.getConnection(url);
					PreparedStatement insertStmt = con.prepareStatement(select)) {
				ResultSet rs = insertStmt.executeQuery();
				while (rs.next()) {
					String name = rs.getString("title");
					String heroine = rs.getString("genre");
					Double rating = rs.getDouble("rating");
					String status = rs.getString("status");
					String poster = rs.getString("poster_image_url");
					System.out.println(name + " " + heroine + " " + rating + " " + status + " " + poster);
				}
			}

		} catch (ClassNotFoundException e) {
			System.out.println("MySQL JDBC Driver not found.");
			e.printStackTrace();
		} catch (SQLException e) {
			System.out.println("SQL Error:");
			e.printStackTrace();
		}
	}
}
