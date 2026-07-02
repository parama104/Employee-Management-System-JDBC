package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import model.Employee;
import util.DBConnection;

public class EmployeeDao {
	
	public void addEmployee(Employee employee) {
		
		
		
		try {
			
			
			//step2:establish the connection
			
			Connection con=DBConnection.getConnection();
			
			//step3:create a statement:
			
			String query="insert into employee values(?,?,?,?)";
			
			PreparedStatement pstmt= con.prepareStatement(query);
			
			pstmt.setInt(1, employee.getId());
			pstmt.setString(2, employee.getName());
			pstmt.setString(3, employee.getDepartment());
			pstmt.setDouble(4, employee.getSalary());
			
			int rows=pstmt.executeUpdate();
			if(rows>0) {
				System.out.println("employee added successfully");
				
				
			}
			pstmt.close();
			con.close();
			
		} catch (SQLException e) {
			
			e.printStackTrace();
		}
		
	}
	
	public void viewEmployee() {
		
		try {
			Connection con=DBConnection.getConnection();
			String query="select*from employee";
			
			PreparedStatement pstmt=con.prepareStatement(query);
			
		      ResultSet rs=pstmt.executeQuery();
		      
		      while(rs.next()) {
		    	  System.out.println("--------------------------");
			      System.out.println("ID         : " + rs.getInt("id"));
			      System.out.println("Name       : " + rs.getString("name"));
			      System.out.println("Department : " + rs.getString("department"));
			      System.out.println("Salary     : " + rs.getDouble("salary"));
		    	  
		      }
		      
		      
		      pstmt.close();
		      con.close();
		      rs.close();
			
		} catch (SQLException e) {
			
			e.printStackTrace();
		}
		
	}
	public void searchEmployee(int id) {
		
		
		
		
		try {
			Connection con=DBConnection.getConnection();
			
			String query="select*from employee where id=?";
			
			PreparedStatement pstmt=con.prepareStatement(query);
			
			pstmt.setInt(1, id);
			
			ResultSet rs=pstmt.executeQuery();
			
			if(rs.next()) {
				System.out.println("----------- Employee -----------");
				System.out.println("ID         : " + rs.getInt("id"));
				System.out.println("Name       : " + rs.getString("name"));
				System.out.println("Department : " + rs.getString("department"));
				System.out.println("Salary     : " + rs.getDouble("salary"));
				
				
			}else {
				System.out.println("employee not found");
			}
			
			pstmt.close();
			con.close();
			rs.close();
			
		} catch (SQLException e) {
			
			e.printStackTrace();
		}
		
	}
	
	public void updateEmployee(Employee employee) {
		
	
		
		try {
			
			Connection con=DBConnection.getConnection();
			
			String query="update employee set name=?,department=?,salary=? where id=?";
			PreparedStatement pstmt=con.prepareStatement(query);
			
			pstmt.setString(1,employee.getName());
			pstmt.setString(2,employee.getDepartment());
			pstmt.setDouble(3,employee.getSalary());
			pstmt.setInt(4,employee.getId());
			
			int rows = pstmt.executeUpdate();

			if (rows > 0) {
			    System.out.println("Employee updated successfully");
			} else {
			    System.out.println("Employee not found");
			}
			pstmt.close();
			con.close();
			
			
			
			
		} catch (SQLException e) {
			
			e.printStackTrace();
		}
		
	}
	
	public void deleteEmployee(int id) {

	    try {
	        Connection con = DBConnection.getConnection();

	        String query = "DELETE FROM employee WHERE id = ?";

	        PreparedStatement pstmt = con.prepareStatement(query);

	        pstmt.setInt(1, id);

	        int rows = pstmt.executeUpdate();

	        if (rows > 0) {
	            System.out.println("Employee deleted successfully");
	        } else {
	            System.out.println("Employee not found");
	        }

	        pstmt.close();
	        con.close();

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}
