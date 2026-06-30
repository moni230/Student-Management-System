package studentmanagement.com;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Menu {
	
	
	
	
//	Reports Module
//	│
//	├── 1. View Students by Course ID
//	├── 2. Count Students in Each Course
//	├── 3. Top Scorer
//	├── 4. Average Marks
//	├── 5. Passed / Failed Students
//	└── 6. Student Count
//	
	
	

	public void showMainMenu() {
		System.out.println("------------------------");	    
		System.out.println("STUDENT MANAGEMENT SYSTEM");
		System.out.println("------------------------");	
		
		System.out.println("1. Student Module");
		System.out.println("2. Course Module");
		System.out.println("3. Reports Module");
		System.out.println("4. Exit");
	}
	
	public void studentModule() {
		System.out.println("---- STUDENT MODULE ----");
		System.out.println("1.Add Student details");
		System.out.println("2.View Student details");
		System.out.println("3.Updat student details");
		System.out.println("4.Search student");
		System.out.println("5.Delete student");
		System.out.println("6.Back");
	}
	
	public void courseModule() {
        System.out.println("---- COURSE MODULE ----");		
		System.out.println("1. Add course details");
		System.out.println("2. View course details");
		System.out.println("3. Update course details");
		System.out.println("4. Search course details");
		System.out.println("5. Delete course details");
		System.out.println("6.Back");
	}
	
	public void reportModule() {
		System.out.println("---- REPORT----");	
		System.out.println("1. list students enrolled in courses");
		System.out.println("2. View students count by enrolled course");
		System.out.println("3. View Highest score student");
		System.out.println("4. Average marks of students");
		System.out.println("5. view Result status");
		System.out.println("6. Total students count");
		System.out.println("7. Back");
	}
	
	
	

}
