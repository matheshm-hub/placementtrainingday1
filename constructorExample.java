package oops;
class Employee{
	int empId;
	String Name;
	String Gender;
	
	Employee(){
		System.out.println("hi");
	}
	Employee(int empId,String Name,String Gender){
		this.empId=empId;
		this.Name=Name;
		this.Gender=Gender;
	}
	void details(){
		System.out.println(this.empId+","+this.Name+","+this.Gender);
		
	}
	
}


public class constructorExample {

	public static void main(String[] args) {
		Employee e1=new Employee(1001,"vv","m");
		Employee e2=new Employee();
		e2.details();
		
		
		
		

	}

}
