package com.jspiders.mysql;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Employe {
	public static void main(String[] args) {
		java.sql.Connection con =null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		String url ="jdbc:mysql://localhost:3306/jdbc?user=root&password=Abhishek@2004";
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println("Sucessfully load and registerd Driver into the jvm");
			con=DriverManager.getConnection(url);
			
//			//insert
//			pstmt=con.prepareStatement("insert into employee values (?,?,?,?)");
//			pstmt.setInt(1,14);
//			pstmt.setString(2, "Abhishek");
//			pstmt.setDouble(3, 75000);
//			pstmt.setString(4, "abhishek@gmail.com");
//			pstmt.executeUpdate();
//			
//			pstmt.setInt(1,15);
//			pstmt.setString(2, "Anavar");
//			pstmt.setDouble(3, 28000);
//			pstmt.setString(4, "kirN@gmail.com");
//			pstmt.executeUpdate();
//			
//			pstmt.setInt(1,16);
//			pstmt.setString(2, "ANKITA");
//			pstmt.setDouble(3, 50000);
//			pstmt.setString(4, "ankita@gmail.com");
//			pstmt.executeUpdate();
			
			//update
			pstmt=con.prepareStatement("update employee set empname= ? where empid=? ");
			pstmt.setString(1, "Karana");
			pstmt.setInt(2, 14);
			pstmt.executeUpdate();
			
			//delete
			pstmt=con.prepareStatement("delete from employee where empname=?");
			pstmt.setString(1, "Anavar");
			pstmt.executeUpdate();
			
			//Read
			pstmt=con.prepareStatement("select*from employee");
		    rs=pstmt.executeQuery();
			while(rs.next()) {
				int empid= (rs.getInt(1));
			   String empname =  (rs.getString(2));
			     double salary= (rs.getDouble(3));
				 String email=(rs.getString(4));
				 System.out.println(empid + "\t" + empname + "\t" + salary + "\t" + email);
				
			}
		}
			catch(ClassNotFoundException | SQLException e) {
				e.printStackTrace();
			}
			finally {
				if(rs!=null) {
					try{
						rs.close();
					}catch(SQLException e) {
						e.printStackTrace();
					}
				}
				if(pstmt!=null){
					try {
						pstmt.close();
					}catch(SQLException e) {
						e.printStackTrace();
					}
				}
				if(con!=null){
					try {
						con.close();
					}catch(SQLException e) {
						e.printStackTrace();
					}
				}
				
				 
					
				}
			}
			
			
			
		
	}


