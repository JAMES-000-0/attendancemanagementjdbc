package attendencemanagement;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class getstudent {
	public void get() {
		  try {
			  String url="jdbc:mysql://127.0.0.1:3306/attendence";
			  String username="root";
			  String password="1234";
			  String Query="select * from users";
			  Connection con=DriverManager.getConnection(url,username,password);
			  Statement st=con.createStatement();
			  ResultSet rs=st.executeQuery(Query);
			  while(rs.next()) {
				  System.out.println(" id:"+ rs.getInt(1));
				  System.out.println("name:"+ rs.getString(2));
				  System.out.println("roll.no:"+ rs.getInt(3));
				  System.out.println("dept:"+ rs.getString(4)); 
			  }
			  con.close();
			
	  }
	   catch(Exception e){
		   e.printStackTrace();
	   }
		   
	   }
	  public static void main(String[]args) {
		  getstudent obj=new getstudent();
		  obj.get();
		  }
}

