package jdbc_dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import db_connection.DatabaseConnection;
import jdbc_model.Employee;
public class Employee_Dao {


//	Insert / Create 

	public void insertEmployee(Employee e1) {

		String query = "insert into employee values (? , ? , ? , ? , ?  , ?)";
		try {
			Connection con = DatabaseConnection.getConnection();

			PreparedStatement ps = con.prepareStatement(query);

			ps.setInt(1, e1.getEmpId());
			ps.setString(2, e1.getEmpName());
			ps.setString(3, e1.getEmail());
			ps.setDouble(4, e1.getSalary());
			ps.setString(5, e1.getCity());
			ps.setInt(6, e1.getDeptId());

			int row = ps.executeUpdate();

			System.out.println(row + " Data Inserted Into Database !!");

			ps.close();
			con.close();

		} catch (Exception e) {
			e.printStackTrace();
		}

	}

// Read / Retrieve *******************

	public void getAllEmployee() {

		String query = "Select * from employee";

		try {
			Connection con = DatabaseConnection.getConnection();

			PreparedStatement ps = con.prepareStatement(query);

			ResultSet rs = ps.executeQuery();

			while (rs.next()) {
				int id = rs.getInt("emp_id");
				String name = rs.getString("emp_name");
				String email = rs.getString("email");
				double salary = rs.getDouble("salary");
				String city = rs.getString("city");

				System.out.println(id + " " + name + " " + email + " " + salary + " " + city + " "

				);

			}
			rs.close();
			ps.close();
			con.close();

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

//	View Employee With Department **************

	public void viewEmployeeWithDepartment() {

		String query = "SELECT e.emp_id, e.emp_name, e.email, e.salary, e.city, d.dept_name " + "FROM employee e "
				+ "INNER JOIN department d " + "ON e.dept_id = d.dept_id";

		try {

			Connection con = DatabaseConnection.getConnection();

			PreparedStatement ps = con.prepareStatement(query);

			ResultSet rs = ps.executeQuery();

			while (rs.next()) {

				int id = rs.getInt("emp_id");
				String name = rs.getString("emp_name");
				String email = rs.getString("email");
				double salary = rs.getDouble("salary");
				String city = rs.getString("city");
				String deptName = rs.getString("dept_name");

				System.out.println(id + " " + name + " " + email + " " + salary + " " + city + " " + deptName);
			}

			rs.close();
			ps.close();
			con.close();

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

//	Get Employee By ID

	public void getEmployeeById(int id) {

		String query = "Select * from employee where emp_id = ?";

		try {
			
			Connection con = DatabaseConnection.getConnection();

			PreparedStatement ps = con.prepareStatement(query);

			ps.setInt(1, id);

			ResultSet rs = ps.executeQuery();

			if (rs.next()) {
				System.out.println("\n======= Employee Found !!");
				int id1 = rs.getInt("emp_id");
				String name = rs.getString("emp_name");
				String email = rs.getString("email");
				double salary = rs.getDouble("salary");
				String city = rs.getString("city");

				System.out.println(id1 + " " + name + " " + email + " " + salary + " " + city + " ");
			} else {
				System.out.println("Employee Not Found !!");
			}

			rs.close();
			ps.close();
			con.close();

		} catch (Exception e) {
			e.printStackTrace();
		}

	}

//	View Employees By Department ***********

	public void viewEmployeesByDepartment(int deptId) {

		String query = "SELECT * FROM employee WHERE dept_id = ?";

		try {
			Connection con = DatabaseConnection.getConnection();

			PreparedStatement ps = con.prepareStatement(query);

			ps.setInt(1, deptId);

			ResultSet rs = ps.executeQuery();

			System.out.println("Employees in Department ID : " + deptId);

			while (rs.next()) {

				int id = rs.getInt("emp_id");
				String name = rs.getString("emp_name");
				String email = rs.getString("email");
				double salary = rs.getDouble("salary");
				String city = rs.getString("city");

				System.out.println(id + " " + name + " " + email + " " + salary + " " + city);
			}

			rs.close();
			ps.close();
			con.close();

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	// Update / Edit

	public void updateEmployee(int id, String email) {

		String query = "update employee set email = ?  where emp_id = ?";

		try {
			
			Connection con = DatabaseConnection.getConnection();

			PreparedStatement ps = con.prepareStatement(query);

			ps.setString(1, email);
			ps.setInt(2, id);

			int row = ps.executeUpdate();

			System.out.println(row + " Data Updated Sucessfully in Database !!");

			ps.close();
			con.close();

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

//	Update Multiple Details Of Employee

	public void updateMultipleDetails(int id, String name, String email, double salary, String city) {

		String query = "Update employee set emp_name = ?, email = ?, salary = ?, city = ? where emp_id = ?";

		try {
			
			Connection con = DatabaseConnection.getConnection();
			PreparedStatement ps = con.prepareStatement(query);

			ps.setString(1, name);
			ps.setString(2, email);
			ps.setDouble(3, salary);
			ps.setString(4, city);
			ps.setInt(5, id);

			int row = ps.executeUpdate();
			System.out.println(row + " Employee Multiple Details Updated Sucessfully !!");

			ps.close();
			con.close();

		} catch (Exception e) {
			e.printStackTrace();
		}

	}

//	Delete / Remove

	public void deleteEmployee(int id) {

		String query = "delete from employee where emp_id = ?";

		try {
			
			Connection con = DatabaseConnection.getConnection();

			PreparedStatement ps = con.prepareStatement(query);

			ps.setInt(1, id);

			int row = ps.executeUpdate();

			System.out.println(row + " Data deleted Sucessfully in Database !!");

			ps.close();
			con.close();

		} catch (Exception e) {
			e.printStackTrace();
		}

	}

}
