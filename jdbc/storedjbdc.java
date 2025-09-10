package jdbc;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.PreparedStatement;

public class storedjbdc {
	public static void main(String[]args) {
		String url = "jdbc:mysql://localhost:3306/college";
		String username = "root";
		String password = "tamil@2005";
		try {
			Connection c = DriverManager.getConnection(url,username,password);
			CallableStatement s = c.prepareCall("{CALL collegedata(?,?,?)}");
			//s.setInt(1,10);
			s.setInt(1,41     );
			s.setString(2,"thiruporur");
			s.setInt(3,2000);
			s.execute();
			s.close();
			System.out.println("stored procedure is called successfully");
		}
		catch(SQLException ex) {
			ex.printStackTrace();
		}
	}

}


