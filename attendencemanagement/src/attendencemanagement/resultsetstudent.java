package attendencemanagement;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.Statement;

public class resultsetstudent {
	public static void main(String[]args) {
		String url="jdbc:mysql://127.0.0.1:3306/attendence";
		  String username="root";
		  String password="1234";
		  try {
			  Connection con=DriverManager.getConnection(url,username,password);
			  Statement st=con.createStatement();
			  ResultSet rs=st.executeQuery("select * from user");
			  ResultSetMetaData rsm=rs.getMetaData();
			  System.out.println("column count:"+rsm.getColumnCount());
			  for(int i=1;i<=rsm.getColumnCount();i++) {
				  System.out.println("column name:"+rsm.getColumnName(i));
				  System.out.println("column type:"+rsm.getColumnTypeName(i));
				  
			  }
		  }
		  catch(Exception e) {
			  e.printStackTrace();
		  }
	}
}
