package jdbc;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.PreparedStatement;

public class supermarket {
	public static void main(String[]args) {
		String url = "jdbc:mysql://localhost:3306/supermarket";
		String username = "root";
		String password = "tamil@2005";
		try {
			Connection c = DriverManager.getConnection(url,username,password);
			String sql = "INSERT INTO products (productname,category,price,quantity) values (?,?,?,?)";
			PreparedStatement s = c.prepareStatement(sql);
			s.setString(1,"graps");
			s.setString(2,"fruit");
			s.setDouble(3,19.00);
			s.setFloat(4,90);
			int rows = s.executeUpdate();
			if(rows>0) {
				System.out.println("Successfully inserted");
			}
		}
		catch(SQLException ex) {
			ex.printStackTrace();
		}
	}

}
