package app;
import java.sql.Connection;
import java.util.Scanner;

import dao.EmployeeDao;
import model.Employee;
import util.DBConnection;

public class Main {
	
	
	    public static void main(String[] args) {

	        Connection con = DBConnection.getConnection();

	        if (con != null) {
	            System.out.println("Database Connected Successfully!");
	        } else {
	            System.out.println("Connection Failed!");
	        }
//	        
	        
	        Scanner sc =new Scanner(System.in);
	       
	        
	        EmployeeDao dao=new EmployeeDao();
	        
	        

	            while (true) {

	                System.out.println("\n===== Employee Management System =====");
	                System.out.println("1. Add Employee");
	                System.out.println("2. View Employees");
	                System.out.println("3. Search Employee");
	                System.out.println("4. Update Employee");
	                System.out.println("5. Delete Employee");
	                System.out.println("6. Exit");

	                System.out.print("Enter your choice: ");
	                int choice = sc.nextInt();
	                sc.nextLine();

	                switch (choice) {

	                case 1:
	                
	                    System.out.print("Enter ID: ");
	                    int id = sc.nextInt();
	                    sc.nextLine();

	                    System.out.print("Enter Name: ");
	                    String name = sc.nextLine();

	                    System.out.print("Enter Department: ");
	                    String department = sc.nextLine();

	                    System.out.print("Enter Salary: ");
	                    double salary = sc.nextDouble();

	                    Employee employee = new Employee(id, name, department, salary);

	                    dao.addEmployee(employee);

	                    
	                    break;

	                case 2:
	                    dao.viewEmployee();
	                    break;

	                case 3:
	                    System.out.print("Enter Employee ID: ");
	                    int searchId = sc.nextInt();
	                    dao.searchEmployee(searchId);
	                    break;

	                case 4:
	                    
	                
	                    System.out.print("Enter Employee ID: ");
	                    int Updateid = sc.nextInt();
	                    sc.nextLine();

	                    System.out.print("Enter New Name: ");
	                    String Updatename = sc.nextLine();

	                    System.out.print("Enter New Department: ");
	                    String Updatedepartment = sc.nextLine();

	                    System.out.print("Enter New Salary: ");
	                    double Updatesalary =sc.nextDouble();
	                    Employee employee1 = new Employee(Updateid, Updatename, Updatedepartment, Updatesalary);
	                    
	                    dao.updateEmployee(employee1);

	                case 5:
	                    System.out.print("Enter Employee ID to delete: ");
	                    int deleteId = sc.nextInt();
	                    dao.deleteEmployee(deleteId);
	                    break;

	                case 6:
	                    System.out.println("Thank you!");
	                    sc.close();
	                    return;

	                default:
	                    System.out.println("Invalid choice.");
	                }
	            }
	        
   
	    }
	}

