package studentmanagement.com;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.sql.*;
	
	 // StudentManager - It manages all the activities performed in the SMP.
	public class TaskManager {
		
		//scanner class used to get the input from the user.
		Scanner sc = new Scanner(System.in);
		
		
		//addStudent() - it add the details of the students.
		public void addStudent(int id,String name, String gender, String email, String phoneNo, String department, int courseid,double marks) throws IOException, SQLException {

			String usergrade= calculateGrade(marks);
			
			Student s = new Student(id,name, gender, email, phoneNo, department,courseid, marks,usergrade);
			
			Connection con = DBConnection.getConnection();
			
			 String query = "INSERT INTO students VALUES(?,?,?,?,?,?,?,?,?)";
			 
			 PreparedStatement ps = con.prepareStatement(query);
			 
			 ps.setInt(1, id);
			 ps.setString(2, name);
			 ps.setString(3,gender);
			 ps.setString(4, email);
			 ps.setString(5, phoneNo);
			 ps.setString(6, department);
			 ps.setInt(7,courseid);
			 ps.setDouble(8, marks);
			 ps.setString(9, usergrade);
			  
			 
			 ps.executeUpdate();
			 
			 con.close();
			 
			 System.out.println("Details added successfully!");
			 
			
			
		}
		
		
		//viewStudent() - used to view the stored student details by arraylist.
		public void viewStudent() throws SQLException {
			
			Connection con = DBConnection.getConnection();
			String query = "SELECT s.id, s.name, s.gender, s.email, s.phoneNo, s.department,s.courseid,c.coursename, s.marks, s.grade FROM students as s JOIN courses as c where s.courseid=c.courseid";
			Statement st = con.createStatement();
			ResultSet rs = st.executeQuery(query);
			
			while(rs.next()) {
				System.out.println("ID :" +rs.getInt(1));
				System.out.println("Name: "+rs.getString(2));
				System.out.println("Gender:"+rs.getString(3));
				System.out.println("Email: "+rs.getString(4));
				System.out.println("Phone No: "+rs.getLong(5));
				System.out.println("Department: "+rs.getString(6));
				System.out.println("Course ID: "+rs.getInt(7));
				System.out.println("Course Name: "+rs.getString(8));
				System.out.println("Mark: "+rs.getDouble(9));
				System.out.println("Grade: "+rs.getString(10));
				System.out.println("------------------------");
			}
			
				con.close();
			}
		//updateStudent() -- used to update the details of the student.
		
		public void updateStudent(int stuid) throws IOException, SQLException {
			
			Connection con = DBConnection.getConnection();
			String query = "UPDATE students "
					+ "SET name=?,"
					+ " gender=?,"
					+ "email=?,"
					+ "phoneNo=?,"
					+ "department=?,"
					+ "courseid=?,"
					+ "marks=?, "
					+ "grade=?	"
					+ "WHERE id=?";
			PreparedStatement pt = con.prepareStatement(query);
			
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
			int marks = sc.nextInt();
			
			sc.nextLine();
			
			String usergrade = calculateGrade(marks);
			
		
		     pt.setString(1, name);
			 pt.setString(2,gender);
			 pt.setString(3, email);
			 pt.setString(4, phoneNo);
			 pt.setString(5, department);
			 pt.setInt(6,courseid);
			 pt.setDouble(7, marks);
			 pt.setString(8, usergrade);
			 pt.setInt(9, stuid);
			
			 pt.executeUpdate();
			
			 con.close();
			
			System.out.println("student details updated successfully!");
		}
		
		//deleteStudent() - Used to delete the details of the student.
		
		public void deleteStudent(int delid) throws IOException, SQLException {
			Connection con = DBConnection.getConnection();
			String query = "DELETE FROM students WHERE id = ?";
			
			int userid = delid;
			PreparedStatement pt = con.prepareStatement(query);
			pt.setInt(1, userid);
			pt.executeUpdate();
			
			con.close();
			
			System.out.println("Student details deleted successfully!");
			
				
		}
		
		
		//searchStudent() - used to fetch the details of the students based on the id.
		
		public void searchStudent(int search_id) throws SQLException {
			Connection con = DBConnection.getConnection();
			
			String query = "SELECT s.id, s.name, s.gender, s.email,s.phoneNo, s.department, s.courseid, c.coursename,s.marks,s.grade FROM students as s JOIN courses as c ON s.courseid =c.courseid where s.id=?";
			
			int userid =search_id;
			PreparedStatement pt = con.prepareStatement(query);
			pt.setInt(1, userid);
			ResultSet rs = pt.executeQuery();
			
			while(rs.next()) {
				System.out.println("ID :" +rs.getInt(1));
				System.out.println("Name: "+rs.getString(2));
				System.out.println("Gender:"+rs.getString(3));
				System.out.println("Email: "+rs.getString(4));
				System.out.println("Phone No: "+rs.getString(5));
				System.out.println("Department: "+rs.getString(6));
				System.out.println("Course ID: "+rs.getInt(7));
				System.out.println("Course Name: "+rs.getString(8));
				System.out.println("Mark: "+rs.getDouble(9));
				System.out.println("Grade: "+rs.getString(10));
				System.out.println("------------------------");
				
			}
			con.close();
			
			System.out.println("Details fetched successfully!");
		
				
			}

		
		//idIdExists() It helps for validations, to prevent duplicate id creation. 
		
		public boolean isIdExists(int id) throws SQLException {
			
			Connection con = DBConnection.getConnection();
			String query ="SELECT * FROM students WHERE id =?";
			
			PreparedStatement pt = con.prepareStatement(query);
			pt.setInt(1, id);
			
			ResultSet rs = pt.executeQuery();
			
			boolean exists = rs.next();
			
			con.close();
			
		   return exists;
		
		
		}
		
		public boolean isIdNotFound(int id) throws SQLException {
			
			Connection con = DBConnection.getConnection();
			String query = "SELECT * FROM students where id=?";
			PreparedStatement pt = con.prepareStatement(query);
			pt.setInt(1, id);
			ResultSet rs = pt.executeQuery();
			
			boolean idnotfound = rs.next();
			
			return idnotfound;
					
			
		}
		
		
		public String calculateGrade(double marks) {
			
			String grade;
			
			if(marks>=95 && marks<=100) {
				grade ="O+";
			}
					
			else if(marks>=90 && marks<95) {
				 grade ="A+";
				
			}
			else if(marks>=80 && marks<=89) {
				grade ="A";
				
			}
			else if(marks>=70 && marks<=79) {
				grade ="B+";
			}
			else if(marks>=60 && marks<=69) {
				grade ="B";
			}
			else if(marks>=50 && marks<=59) {
				grade ="C";
			}
			
			else if(marks>=40 && marks<=49) {
				grade ="D";
			}
			
			else {
				grade = "-";
			}
			return grade;
			
		}
		
		
		public boolean courseIdExists( int cid) throws SQLException {
			Connection con = DBConnection.getConnection();
			String query ="SELECT * FROM courses WHERE courseid=?";
			PreparedStatement ps = con.prepareStatement(query);
			ps.setInt(1, cid);
			
			ResultSet rs = ps.executeQuery();
						
		    boolean cidexists = rs.next();
		    
		    return cidexists;
		
			
		}
				
		
		public void addCourse(int courseid, String coursename, String duration,double fees) throws SQLException {
			Course c = new Course(courseid, coursename, duration,fees);
			
			Connection con = DBConnection.getConnection();
			String query = "INSERT INTO courses values(?,?,?,?)";
			
			PreparedStatement ps = con.prepareStatement(query);
			ps.setInt(1, courseid);
			ps.setString(2, coursename);
			ps.setString(3, duration);
			ps.setDouble(4, fees);
			
			ps.executeUpdate();
			con.close();
			
			System.out.println("Courses added successfully!");
			
					
		}
		
		public void viewCourses() throws SQLException {
			
			Connection con = DBConnection.getConnection();
			String query ="SELECT * FROM courses";
			Statement st = con.createStatement();
			ResultSet rs = st.executeQuery(query);
			
			while(rs.next()) {
				System.out.println("Course ID :" +rs.getInt(1));
				System.out.println("Course Name: "+rs.getString(2));
				System.out.println("Duration:"+rs.getString(3));
				System.out.println("Fees: "+rs.getDouble(4));			
				System.out.println("------------------------");
			}
			
				con.close();
			}
		
		
		public void updateCourse(int update_cid) throws SQLException {
			
			Connection con = DBConnection.getConnection();
			String query = "UPDATE courses SET coursename=?, duration=?, fees=? WHERE courseid=?";
			PreparedStatement pt = con.prepareStatement(query);
			
			
			System.out.println("Enter course name: ");
			String coursename = sc.nextLine();
			
			System.out.println("Enter duration: ");
			String duration = sc.nextLine();
			
			System.out.println("Enter fees: ");
			double fees = sc.nextDouble();
			
		
			pt.setString(1,coursename);
			pt.setString(2, duration);
			pt.setDouble(3, fees);
			pt.setInt(4, update_cid);
			
			pt.executeUpdate();
			con.close();
			
			System.out.println("Course details updated successfully!");
			
			
		}
		
		public void searchCourse(int search_cid) throws SQLException {
			
			Connection con = DBConnection.getConnection();
			String query = "SELECT * FROM courses WHERE courseid =?";
			PreparedStatement pt = con.prepareStatement(query);
			pt.setInt(1, search_cid);	
           
			ResultSet rs = pt.executeQuery();
			
			while(rs.next()) {
				System.out.println("Course ID :" +rs.getInt(1));
				System.out.println("Course Name: "+rs.getString(2));
				System.out.println("Duration:"+rs.getString(3));
				System.out.println("Fees: "+rs.getDouble(4));
				System.out.println("----------------------");
			}
						
			con.close();
			
			System.out.println("details fetched successfully!");
						
			
		}
			
		
		public void deleteCourse(int delete_cid) throws IOException, SQLException {
			Connection con = DBConnection.getConnection();
			String query = "DELETE FROM courses WHERE courseid = ?";
		
			PreparedStatement pt = con.prepareStatement(query);
			pt.setInt(1, delete_cid);
			pt.executeUpdate();
			
			con.close();
			
			System.out.println("Student details deleted successfully!");
			
		
				
		}
		
	
		public void viewStudentsbyCid() throws SQLException {
			
			Connection con = DBConnection.getConnection();
			String query="SELECT s.id,s.name, s.courseid, c.coursename, c.duration FROM courses as c LEFT JOIN students as s ON s.courseid=c.courseid";
			
			PreparedStatement ps = con.prepareStatement(query);
			ResultSet rs = ps.executeQuery();
			
			while(rs.next()) {
				System.out.println("Student ID: "+rs.getInt("id"));
				String studentName = rs.getString("name");
				if(studentName ==null) {
					studentName="No students enrolled";
				}
				System.out.println("Student Name: "+rs.getString("name"));
				System.out.println("Course id: "+rs.getInt("courseid"));
				System.out.println("Course Name: "+rs.getString("coursename"));
				System.out.println("Duration: "+rs.getString("duration"));
				System.out.println("-------------------------------------");
			}
			
			con.close();
			
			
		}
		
		public void countStudentbyCourse() throws SQLException {
			
			Connection con = DBConnection.getConnection();
			
			String query="SELECT c.coursename, COUNT(s.id) as Total from courses as c LEFT JOIN students as s ON s.courseid=c.courseid group by c.coursename";
			PreparedStatement ps = con.prepareStatement(query);
		    ResultSet rs =  ps.executeQuery();
		   
		   
		   while(rs.next()) {
			  System.out.println("Course name: "+rs.getString("coursename"));
			  System.out.println("Total students: "+rs.getInt("Total"));
			  System.out.println("------------------------------------");
		  }
			con.close();	
			
		}
		
		public void topScorer() throws SQLException {
			
			Connection con = DBConnection.getConnection();
			String query= "SELECT s.name,c.coursename, s.marks FROM students as s JOIN courses as c ON s.courseid=c.courseid WHERE s.marks=(SELECT MAX(marks) as Score FROM students as st WHERE st.courseid=s.courseid)";
			PreparedStatement ps = con.prepareStatement(query);
			ResultSet rs = ps.executeQuery();
			
			while(rs.next()) {
		
			System.out.println("Name: "+rs.getString("name"));
			System.out.println("Course Name: "+rs.getString("coursename"));
			System.out.println("score: "+rs.getDouble("marks"));
			
			}
			con.close();
		}
		
		public void avgMarks() throws SQLException {
			
			
			Connection con = DBConnection.getConnection();
			String query = "SELECT avg(marks) as Average from students";
			
			PreparedStatement ps = con.prepareStatement(query);
			ResultSet rs = ps.executeQuery();
			
			while(rs.next()) {
				System.out.println("Average: "+rs.getDouble("Average"));
				System.out.println("--------------------------------");
			}
			con.close();
			
			
		}
		
		public void passOrFailStudents() throws SQLException {
			
			Connection con = DBConnection.getConnection();
			String query = "SELECT name, marks , CASE WHEN marks>=40 THEN 'PASS' ELSE 'FAIL' END AS Status from students";
			
			PreparedStatement ps = con.prepareStatement(query);
	        ResultSet rs = ps.executeQuery();
			
			while(rs.next()) {
				System.out.println("Name: "+rs.getString("name"));
				System.out.println("Mark: "+rs.getDouble("marks"));
				System.out.println("Status: "+rs.getString("Status"));
				System.out.println("--------------------------------");
			}
			con.close();
			
			
		}
		
		public void studentCount() throws SQLException {
			
			
			Connection con = DBConnection.getConnection();
			String query = "SELECT COUNT(id) as Students_Count from students";
			
			PreparedStatement ps = con.prepareStatement(query);
	        ResultSet rs = ps.executeQuery();
	        
	        while(rs.next()) {
				System.out.println("Total Students: "+rs.getInt("Students_Count"));
				System.out.println("--------------------------------------------");
		
		}
	        con.close();
	        
		}
				
		}
		
		
		
	
		
			
