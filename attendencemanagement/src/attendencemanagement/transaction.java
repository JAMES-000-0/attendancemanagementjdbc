package attendencemanagement;

import java.sql.Connection;
import java.sql.Date;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class transaction {
	public static void main(String[] args) {
		String url = "jdbc:mysql://127.0.0.1:3306/attendence";
		String username = "root";
		String password = "1234";
		String Query = "insert into log values(?,?,?,?)";
	
		try {
			Connection con = DriverManager.getConnection(url, username, password);
			con.setAutoCommit(false);
			PreparedStatement pst = con.prepareStatement(Query);
			pst.setInt(1, 0);
			pst.setInt(2, 105);
			pst.setDate(3,Date.valueOf("2026-10-26"));
			pst.setString(4,"present");
			pst.executeUpdate();
			con.commit();
			con.close();
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
}

