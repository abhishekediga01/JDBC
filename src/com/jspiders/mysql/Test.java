package com.jspiders.mysql;
import java.sql.Connection;
import java.sql.DriverManager;

public class Test {
	public static void main(String[] args) {
		String url="jdbc:mysql://localhost:3306/jdbc?user=root&password=Abhishek@2004";
		Connection con=null;
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println("Drive loaded and register succefully");
			con=DriverManager.getConnection(url);
			System.out.println("Database connected succefully");
			con.close();
		}
		catch(Exception e) {
			e.printStackTrace();
}
	}

}
