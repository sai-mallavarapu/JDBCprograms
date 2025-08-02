package day12;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.mysql.cj.protocol.Resultset;

public class JdbcProgram {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/wiprodatabase";
        String user = "root";
        String password = "12345";
        String query="select * from studentdata";
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(url, user, password);
            PreparedStatement ps=con.prepareStatement(query);

            ResultSet rs=ps.executeQuery();
            while(rs.next()) {
            int id=rs.getInt("id");
            String name=rs.getString("name");
            String email=rs.getString("email");
            System.out.println(id+" "+name+" "+" "+email);
            }

            con.close();

        } catch (ClassNotFoundException e) {
            System.out.println("Class not found.");
            e.printStackTrace();
        } catch (SQLException e) {
            System.out.println("Failed to connect to database");
            e.printStackTrace();
        }
    }
}
