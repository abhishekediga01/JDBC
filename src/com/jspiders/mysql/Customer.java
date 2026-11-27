package com.jspiders.mysql;
import java.sql.Connection;
import java.sql.CallableStatement;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;


public class Customer {
	public static void main(String[] args) {

		String url="jdbc:mysql://localhost:3306/jdbc?user=root&password=Abhishek@2004";
		Connection con =null;
		CallableStatement pstmt = null;
		ResultSet rs = null;

		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println("Driver load succefully");
			con=DriverManager.getConnection(url);
			//Insert
			pstmt=con.prepareCall("{call aadcustomer(?,?,?)}");// create statement and platform
			pstmt.setInt(1, 24);
			pstmt.setString(2, "Abhishek");
			pstmt.setString(3, "haveri");
			pstmt.executeUpdate();
			
			pstmt.setInt(1, 25);
			pstmt.setString(2, "jayasha");
			pstmt.setString(3, "mumbai");
			pstmt.executeUpdate();
			
			pstmt.setInt(1, 26);
			pstmt.setString(2, "amitasha");
			pstmt.setString(3, "Dehli");
			pstmt.executeUpdate();
			
			//update
			pstmt=con.prepareCall("{call updatecustomer(?,?)}");
			pstmt.setInt(1, 2);
			pstmt.setString(2, "Bengluru");
			pstmt.executeUpdate();
			
			//delete
			pstmt=con.prepareCall("{call deletecustomer(?)}");   
			pstmt.setInt(1, 3);
			pstmt.executeUpdate();
			
			//select
			pstmt=con.prepareCall("{call excutecustomer()}");  
			rs=pstmt.executeQuery();
			while(rs.next()) {
				int customer_id=(rs.getInt(1));
				String cname=(rs.getString(2));
				String city = (rs.getString(3));
				System.out.println(customer_id + " | " + cname  +  " | "  +  city);  
			}

		}
		catch(ClassNotFoundException | SQLException e) {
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
			if(pstmt!=null) {
				try {
					pstmt.close();
				}catch(SQLException e) {
					e.printStackTrace();
				}
			}
			if(con!=null) {
				try {
					pstmt.close();
				}catch(SQLException e) {
					e.printStackTrace();
				}

			}
		}

	}
}
