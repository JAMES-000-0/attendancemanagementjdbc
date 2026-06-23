package attendencemanagement;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;


public class insertstusent {
	public void insert() {
		  try {
			  String url="jdbc:mysql://127.0.0.1:3306/attendence";
			  String username="root";
			  String password="1234";
			  String Query="insert into attendence.users values(?,?,?,?)";
			  Connection con=DriverManager.getConnection(url,username,password);
			  PreparedStatement pst=con.prepareStatement(Query);
			  pst.setInt(1, 0);
			  pst.setString(2, "raam");
			  pst.setInt(3, 105);
			  pst.setString(4, "CSE");
			  pst.executeUpdate();
			  con.close();
			  System.out.println("success");
	  }
	   catch(Exception e){
		   e.printStackTrace();
	   }
		   
	   }
	  public static void main(String[]args) {
		  insertstusent obj=new insertstusent();
		  obj.insert();
		  }
	}

