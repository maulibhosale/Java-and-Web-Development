package com.hibdemo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class Demo {
	
	public static void main(String[] args)throws Exception
	{
		//String s ="create table userinfo(id int, name varchar(20), age int, address varchar(20))";
		String s="insert into userinfo values(102,'Om',21,'pcmc')";
		Class.forName("com.mysql.cj.jdbc.Driver");   //1
		Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/db","root","Mauli4646");  //2
		Statement stmt=con.createStatement();    //3
		int i = stmt.executeUpdate(s);           //4
		System.out.println(i);
		con.close();                             //5
		System.out.println("Done.");
			
	}
}
