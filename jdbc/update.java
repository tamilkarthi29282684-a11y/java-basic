
package jdbc;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.PreparedStatement;

public class update {
	public static void main(String[]args) {
		String url = "jdbc:mysql://localhost:3306/supermarket";
		String username = "root";
		String password = "tamil@2005";
		try {
			Connection c = DriverManager.getConnection(url,username,password);
			String sql = "UPDATE PRODUCTS SET productname=?,category=?,price=? WHERE quantity=?";
			PreparedStatement s = c.prepareStatement(sql);
			//s.setInt(1,10);
			s.setString(1,"strawberry");
			s.setString(2,"fruit");
			s.setDouble(3,19.00);
			s.setFloat(4,90);
			
			int rows = s.executeUpdate();
			if(rows>0) {
				System.out.println("Successfully update");
			}
			c.close();
		}
		catch(SQLException ex) {
			ex.printStackTrace();
		}
	}

}

