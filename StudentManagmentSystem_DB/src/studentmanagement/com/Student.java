package studentmanagement.com;

public class Student {
	
	// field of Students details
	
	int id;
	String name;
    String gender;
    String email;
    String phoneNo;
    String department;
    int courseid;
	double marks;
	String grade;

	
	// using constructor to access fields.
	public Student(int id,String name, String gender, String email, String phoneNo, String department, int courseid,double marks,String grade) {
		this.id = id;
		this.name = name;
		this.gender = gender;
		this.email = email;
		this.phoneNo = phoneNo;	
		this.department = department;
		this.courseid = courseid;
		this.marks = marks;
		this.grade = grade;
		
	}	
	
	
}


