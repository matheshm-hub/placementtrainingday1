package oops;
class Student{
	int StudentId;
	String Name;
	int Age;
	String Gender;
	
	void setvalues(int StudentId,String Name,int Age,String Gender) {
		this.StudentId=StudentId;
		this.Name=Name;
		this.Age=Age;
		this.Gender=Gender;
		
	}

}

public class school_system {

	public static void main(String[] args) {
		Student s1=new Student();
		//s1.StudentId=100;
		//s1.Name="qwertyu";
		//s1.Age=10;
		//s1.Gender="Male";
		s1.setvalues(100, "cvbn", 19, null);
		
		System.out.println("studentid:"+s1.StudentId+" name:"+s1.Name);
		

	}

}
