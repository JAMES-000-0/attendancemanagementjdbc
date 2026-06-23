package attendencemanagement;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class updatestudent {
	public void update() {
		  try {
			  String url="jdbc:mysql://127.0.0.1:3306/attendence";
			  String username="root";
			  String password="1234";
			  String Query="update users set name='jamesj' where id=105";
			  Connection con=DriverManager.getConnection(url,username,password);
			  PreparedStatement pst=con.prepareStatement(Query);
			  pst.executeUpdate();
			  con.close();
			  System.out.println("success");
	  }
	   catch(Exception e){
		   e.printStackTrace();
	   }
		   
	   }
	  public static void main(String[]args) {
		  updatestudent obj=new updatestudent();
		  obj.update();
		  }
}
