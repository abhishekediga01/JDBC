package com.jspiders.mysql;
import java.sql.*;
import java.util.Scanner;

public class User {
	public static void main(String[] args) {
		String url="jdbc:mysql://localhost:3306/jdbc?user=root&password=Abhishek@2004";
		Connection con = null;
		PreparedStatement pstmt =null;
		ResultSet rs =null;
		Scanner sc = new Scanner(System.in);
		try{
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println("Driver load and register succefully");
			con=DriverManager.getConnection(url);
			System.out.println("Connection estblished with database");
			System.out.println("Enter usename:");
			String uname=sc.next();
			System.out.println("Enter password:");
			String pass=sc.next();
			pstmt=con.prepareStatement("select*from user1 where username=? and password=?");
			pstmt.setString(1, uname);
			pstmt.setString(2, pass);
			rs=pstmt.executeQuery();
			if(rs.next()) {
				System.out.println("login succefully");
			}
			else {
				System.out.println("Invalid username or password");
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
