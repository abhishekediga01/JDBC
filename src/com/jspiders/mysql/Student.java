package com.jspiders.mysql;
import java.sql.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import java.sql.ResultSet;

public class Student {
	public static void main(String[] args) {
		String url ="jdbc:mysql://localhost:3306/jdbc?user=root&password=Abhishek@2004";
		Connection con = null;
		PreparedStatement pstmt = null;
		ResultSet rs =null;
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println("Driver loaded succefully");
			con=DriverManager.getConnection(url);
			System.out.println("connection estblished succefully");
			pstmt=con.prepareStatement("insert into student values(?,?,?)");
			pstmt.setInt(1,2);
			pstmt.setString(2, "Kiran");
			pstmt.setDouble(3, 80.00);
			pstmt.executeUpdate();
			pstmt=con.prepareStatement("select sname from student where sid = ?");
			pstmt.setInt(1, 2);
			rs =pstmt.executeQuery();
			while(rs.next()) {
				String ssname=rs.getString(1);
				System.out.println(ssname );
			}
		}
		catch(ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}
		finally {
			try {
				if(rs!=null)
					rs.close();
				if(pstmt!=null) 
					pstmt.close();
				if(con!=null) 
					con.close();
			}

				catch(SQLException e) {
					e.printStackTrace();
				}
			}
		}
	}


