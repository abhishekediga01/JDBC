package com.jspiders.mysql;
import  java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import  java.sql.Statement;

public class Database {
	public static void main(String[] args) {
		String url="jdbc:mysql://localhost:3306/jdbc?user=root&password=Abhishek@2004";
		Connection con =null;
		Statement stmt=null;
		ResultSet rs = null;
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println("Driver load and register Succefully");
			con=DriverManager.getConnection(url);
			System.out.println("Connection estblished succefully with the database");
			stmt=con.createStatement();
			System.out.println("Statement or platform is creted succefully");
			//insert
			stmt.executeUpdate("insert into product2 values (41,'laptop',45000.00)");
			stmt.executeUpdate("insert into product2 values (22,'cellphone',55000.00)");
			stmt.executeUpdate("insert into product2 values (23,'cellphone',55000.00)");
			System.out.println("records are insertd");
			//update
			stmt.executeUpdate("update product2 set pname='phone' where pid=14"  );
			System.out.println("product updated succefully");
			//read
			 rs=stmt.executeQuery("select*from product2");
			while(rs.next()) {
				int pidd=rs.getInt(1);
				String pname = rs.getString(2);
				Double pprice = rs.getDouble(3);
				System.out.println(pidd + "\t" + pname + "\t" + pprice );
			}
			//Delete
			stmt.executeUpdate("delete from product2 where pid= 23");
			System.out.println("Deleted succefully");
			
		}
		catch( ClassNotFoundException |SQLException e) {
			e.printStackTrace();
		}
		finally {
			if(rs!=null) {
				try {
					rs.close();
					}
				catch(SQLException e) {
					e.printStackTrace();
				}
			}
			if(stmt!=null) {
				try {
					stmt.close();
					}
				catch(SQLException e) {
					e.printStackTrace();
				}
			}
			if(con!=null) {
				try {
					con.close();
				}
				catch(SQLException e) {
					e.printStackTrace();
				}
			}
		}
		
	}

}
