package jdbc_model;

public class Employee {

	private int empId;
	private String empName;
	private String email;
	private double salary;
	private String city;
	private int deptId;
	
	public Employee() {
		
	}

	public Employee(int empId, String empName, String email ,double salary, String city ,int deptID) {
		super();
		this.empId = empId;
		this.empName = empName;
		this.email = email;
		this.salary = salary;
		this.city = city;
		this.deptId = deptID;
	
	}

	public int getEmpId() {
		return empId;
	}

	public void setEmpId(int empId) {
		this.empId = empId;
	}

	public String getEmpName() {
		return empName;
	}

	public void setEmpName(String empName) {
		this.empName = empName;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}
	

	public double getSalary() {
		return salary;
	}

	public void setSalary(double salary) {
		this.salary = salary;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public int getDeptId() {
		return deptId;
	}

	public void setDeptId(int deptId) {
		this.deptId = deptId;
	}
	
	
	
}
