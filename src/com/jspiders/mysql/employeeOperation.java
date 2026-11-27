package com.jspiders.mysql;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;

public class employeeOperation {
	public static void main(String[] args) {
		Connection con=null;
		CallableStatement cstmt=null;
		ResultSet rs=null;
		String url="jdbc:mysql://localhost:3306/jdbc?user=root&password=Abhishek@2004";
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println("Driver is register and load succefully");
			con=DriverManager.getConnection(url);
			System.out.println("Connection is estblished sucefully");
//			//insert
//			cstmt=con.prepareCall("{call jdbc.employeeOperations(?,?,?)}");
//			cstmt.setInt(1, 14);
//			cstmt.setString(2, "kamini");
//			cstmt.setDouble(3, 580000);
//			cstmt.executeUpdate();
			//update
			cstmt=con.prepareCall("{call jdbc.employeeOperations(?,?)}");
			cstmt.setDouble(1, 650000);
			cstmt.setInt(2, 3);
			cstmt.executeUpdate();
//			//Delete
//			cstmt=con.prepareCall("{call jdbc.employeeOperations(?)}");
//			cstmt.setInt(1, 1);
//			cstmt.executeUpdate();
//			//read
//			cstmt=con.prepareCall("{call jdbc.employeeOperations()}");
//	        rs=cstmt.executeQuery();
//	        while(rs.next()) {
//	        	int empid=rs.getInt(1);
//	        	String empname=rs.getString(2);
//	        	double empsalary=rs.getDouble(3);
//	        	System.out.println(empid +"/t"+empname+"/t"+empsalary);
//	        }
			


			
		}
		catch(ClassNotFoundException|SQLException e) {
			e.printStackTrace();
		}
		finally {
			try {
				if(rs!=null)
					rs.close();
				if(cstmt!=null)
					cstmt.close();
				if(con!=null)
					con.close();
			}
			catch(SQLException e) {
				e.printStackTrace();
			}
		}
	}

}
