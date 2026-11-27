package com.jspiders.mysql;
import java.sql.*;
import java.sql.DriverManager;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.SQLException;



public class product1 {
	public static void main(String[] args) {
		String url ="jdbc:mysql://localhost:3306/jdbc?user=root&password=Abhishek@2004";
		Connection con =null;
		Statement stmt=null;
		ResultSet rs =null;
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");//we get here classnotfoundexception
			System.out.println("Driver load and ragister into jvm succefully");
			con=DriverManager.getConnection(url);//we get here checked SQLException 
			stmt=con.createStatement();
			//Insert
			int insertResult=stmt.executeUpdate("insert into product values (7,'pen',45000.00)");
			System.out.println(insertResult + "row updated");
			insertResult=stmt.executeUpdate("insert into product values (8,'bottle',55000.00)");
			System.out.println(insertResult + "row updated");
			insertResult=stmt.executeUpdate("insert into product values (9,'laptop21',45000.00)");
			System.out.println(insertResult + "row updated");
			//delete
			int deletResult = stmt.executeUpdate("delete from product where pid=1");
			System.out.println(deletResult + "row deleted");
			//update
			int updateResult = stmt.executeUpdate("update product set pname='phone' where pid=1");
			System.out.println(updateResult + "row updated");
			//select
			rs=stmt.executeQuery("select*from product");
			while(rs.next()) {
				 int pid=rs.getInt(1);
				String pname =rs.getString(2);
				double price=rs.getDouble(3);
				System.out.println(pid+ "\t" + pname + "\t" + price);
			}

		}
		catch(ClassNotFoundException|SQLException e) {
			e.printStackTrace();
		}
		finally {
			if(rs!=null) {
				try {
					rs.close();
				}catch(SQLException e) {
					e.printStackTrace();
				}
			}
			if(stmt!=null) {
				try {
					stmt.close();
				}catch(SQLException e) {
					e.printStackTrace();
				}
			}
			if(con!=null) {
				try {
					con.close();
				}catch (SQLException e) {
					e.printStackTrace();
				}
			}
		}
	}


}
