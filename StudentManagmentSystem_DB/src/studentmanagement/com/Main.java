package studentmanagement.com;

import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
	
	public static void main(String[] args) throws InterruptedException, IOException, SQLException {
	
		
		Scanner sc = new Scanner(System.in);
		
		//call the studentManager class by creating objects.
		TaskManager sm = new TaskManager();	
		
		Menu m = new Menu();
		
		int choice;
	
		do {
		
		
		System.out.println("------------------------");	    
		System.out.println("STUDENT MANAGEMENT SYSTEM");
		System.out.println("------------------------");	
		
		System.out.println("1. Student Module");
		System.out.println("2. Course Module");
		System.out.println("3. Reports Module");
		System.out.println("4. Exit");
		
		
        System.out.println("Enter the choice: ");
		
		choice = sc.nextInt();
		
		sc.nextLine();
		
		
		switch(choice) {
		
		
		case 1:
		
		int studentchoice;
		do {
			
		m.studentModule();
		System.out.println("Enter the choice: ");
		 studentchoice = sc.nextInt();
		 
		 switch(studentchoice) {
		 
		 
		    case 1: 
	        
			System.out.println("Enter ID: ");
			int id = sc.nextInt();
			
			// call the isIdExists() to avoid duplicate id creation.
			
			if(sm.isIdExists(id)) {
				System.out.println("ID already exists!");
				break;
				
			}

			sc.nextLine();
			
			System.out.println("Enter name: ");
			String name = sc.nextLine();
			
			System.out.println("Enter Gender: ");
			String gender = sc.nextLine();
			
			System.out.println("Enter email-id: ");
			String email = sc.nextLine();
			
			System.out.println("Enter Phone Number: ");
			String phoneNo = sc.nextLine();
		
			System.out.println("Enter department name: ");
			String department =sc.nextLine();
			
			System.out.println("Enter Course-id: ");
			int courseid = sc.nextInt();
	
			System.out.println("Enter Marks: ");
			double marks = sc.nextInt();

			
			sm.addStudent(id,name,gender,email,phoneNo, department,courseid, marks);
			break;
		
         case 2:
			System.out.println("--Student Details--\n");
			
			//call this method to view the student details.
			sm.viewStudent();
			break;
				
	     case 3:
		  //update case for modification.
	    	System.out.println("Enter student ID to update details: ");
	    	int stuid = sc.nextInt();
	    	sc.nextLine();
	    	if(sm.isIdNotFound(stuid)==false) {
	    		System.out.println("ID not found!");
	    		break;
	    	}
	    	else {
	    		sm.updateStudent(stuid);
		    	break;
	    		
	    	}
	    	
	    	
         case 4:
		  
		  //search case: used to fetch details of the student.
		  System.out.println("Enter student id: ");
		  int search_id = sc.nextInt();
		  
		 if(sm.isIdNotFound(search_id)==false) {
			 System.out.println("ID not found!");
			 break;
			 
		 }
		 else {
			 sm.searchStudent(search_id);
			 break; 
		 }

		case 5:
			
			//deletion case.
			System.out.println("Enter student ID: ");
			int delid = sc.nextInt();
			
			if(sm.isIdNotFound(delid)==false) {
				System.out.println("ID not found!");
				break;
			}
			else {
				sm.deleteStudent(delid);
				break;
			}
			
		 case 6:
			System.out.println("Returning to Home Page");
			
		 }
		}
		while(studentchoice!=6);
		break;
				
			
	   case 2:
	    int coursechoice;
	  
	    do {
		  m.courseModule();
    	  System.out.println("Enter the choice: ");
		  coursechoice = sc.nextInt();
		  
		  switch(coursechoice) {
		  case 1:
	
			System.out.println("Enter Course ID: ");
			int cid = sc.nextInt();
			
			// call the isIdExists() to avoid duplicate id creation.
			
			if(sm.courseIdExists(cid)) {
				System.out.println("ID already exists!");
				
			}
			
			else {
				
			sc.nextLine();
			
			System.out.println("Enter Course name: ");
			String coursename = sc.nextLine();
			
			System.out.println("Enter duration: ");
			String duration = sc.nextLine();
			
			System.out.println("Enter fees: ");
			double fees = sc.nextDouble();
			
			sm.addCourse(cid,coursename, duration,fees);		
			}
			break;
			
			
			
		case 2:
			System.out.println("---Course details---");
			sm.viewCourses();
			break;
			
			
		case 3:
			System.out.println("Enter course id");
			int update_cid = sc.nextInt();
			if(sm.courseIdExists(update_cid)==false) {
				System.out.println("ID not exists!");
			}
			else {
				sm.updateCourse(update_cid);
			}
			break;
			
			
		case 4:
			System.out.println("Enter course id");
			int search_cid = sc.nextInt();
			if(sm.courseIdExists(search_cid)==false) {
				System.out.println("ID not exists!");
			}
			else {
				sm.searchCourse(search_cid);
			}
			break;
					
			
		case 5:
			System.out.println("Enter course id");
			int delete_cid = sc.nextInt();
			if(sm.courseIdExists(delete_cid)==false) {
				System.out.println("ID not exists!");
			}
			else {
				sm.deleteCourse(delete_cid);
			}
			break;
			
		case 6:
			System.out.println("Return to Home Page");
			break;
			
		  }
	    }while(coursechoice!=6);
	     break;
		
		case 3:
			int studentreport;
			
			do {
				m.reportModule();
			    System.out.println("Enter a choice: ");
			    studentreport = sc.nextInt();
			
			switch(studentreport) {
			case 1:
				
			m.reportModule();
			System.out.println("----List students details with enrolled courses----\n");
			sm.viewStudentsbyCid();
			break;
			
			
		   case 2:
			System.out.println("---Total number of students---\n");
			sm.countStudentbyCourse();
			break;
									
		   case 3:
			System.out.println("---Highest Score Details---\n");
			sm.topScorer();
			break;
			
		   case 4:
			System.out.println("Average marks of students\n");
			sm.avgMarks();
			break;
			
		   case 5:
			System.out.println("Students Result\n");
			sm.passOrFailStudents();
			break;
			
			
		   case 6:
			System.out.println("---Total Students---\n");
			sm.studentCount();
			break;
			
			
		  case 7:
			
			//Application exited.
			System.out.println("Return to Home Page");
			break;
			
			}
			}while(studentreport!=7);
			break;
			
			
	 case 4:
				System.out.println("Application Exited, Thank you!");
				break;
			
			
	 default:
	    	
	    	//It gets run when the number is greater than 6
	    	System.out.println("Invalid Option, choose number between 1 and 4");
		
		}
		}
		
		while(choice!=4);
		//Thread.sleep(3000);*/
		sc.close();
		
	}

}
	

