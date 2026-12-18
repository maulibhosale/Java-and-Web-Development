package sqldemo;

import java.sql.*;

public class Demo2 {
	
	
	public static void main(String[] args) throws Exception
	{
		
		String s = "select * from userinfo";
		Class.forName("com.mysql.cj.jdbc.Driver");   //1
		Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/db","root","Mauli4646");  //2
		Statement stmt=con.createStatement();    //3
		
		ResultSet rs = stmt.executeQuery(s);    //4
		while(rs.next()) {
			System.out.println(rs.getInt("id"));
			System.out.println(rs.getString("name"));
			System.out.println(rs.getString("address"));
			System.out.println(rs.getInt("age"));
			System.out.println();
		}
		con.close();  //5
		
	}
	
	
	

}
