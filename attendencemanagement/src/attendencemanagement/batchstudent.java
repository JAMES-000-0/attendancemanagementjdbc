package attendencemanagement;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.sql.Date;

public class batchstudent {
	public static void main(String[]args) {
		String url="jdbc:mysql://127.0.0.1:3306/attendence";
		  String username="root";
		  String password="1234";
		  try {
			
			  Connection con=DriverManager.getConnection(url,username,password);
			  Statement st=con.createStatement();
			
			  st.addBatch("insert into users values(0,'tharun',106,'ECE')");
			  st.addBatch("insert into users values(0,'james',107,'EEE')");
			  st.executeBatch();
			  st.addBatch("insert into log values(0,106,'2026-10-26','present')");
			  st.addBatch("insert into log values(0,107,'2026-10-26','absent')");
			  st.executeBatch();
		  }
		  catch(Exception e){
			  e.printStackTrace();
		  }     
	}

}
