package jdbc_menu_driven;
import java.util.Scanner;
import jdbc_dao.Employee_Dao;
import jdbc_model.Employee;

public class MenuConnector {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Employee_Dao dao = new Employee_Dao();

        while (true) {

            System.out.println("\n=================================");
            System.out.println("EMPLOYEE MANAGEMENT SYSTEM");
            System.out.println("=================================");
            System.out.println("1. Add Employee");
            System.out.println("2. View All Employees");
            System.out.println("3. Search Employee By ID");
            System.out.println("4. Update Employee Email");
            System.out.println("5. Update Multiple Details");
            System.out.println("6. Delete Employee");
            System.out.println("7. View Employee With Department");
            System.out.println("8. View Employees By Department");
            System.out.println("9. Exit");

            System.out.print("Enter Choice : ");
            int choice = sc.nextInt();

            switch (choice) {

            case 1:

                System.out.print("Enter Employee ID : ");
                int id = sc.nextInt();
                sc.nextLine();

                System.out.print("Enter Name : ");
                String name = sc.nextLine();

                System.out.print("Enter Email : ");
                String email = sc.nextLine();

                System.out.print("Enter Salary : ");
                double salary = sc.nextDouble();
                sc.nextLine();

                System.out.print("Enter City : ");
                String city = sc.nextLine();

                System.out.print("Enter Department ID : ");
                int deptId = sc.nextInt();

                Employee e1 =
                        new Employee(id,
                                     name,
                                     email,
                                     salary,
                                     city,
                                     deptId);

                dao.insertEmployee(e1);

                break;

            case 2:

                dao.getAllEmployee();

                break;

            case 3:

                System.out.print("Enter Employee ID : ");
                int empId = sc.nextInt();

                dao.getEmployeeById(empId);

                break;

            case 4:

                System.out.print("Enter Employee ID : ");
                int updateId = sc.nextInt();
                sc.nextLine();

                System.out.print("Enter New Email : ");
                String newEmail = sc.nextLine();

                dao.updateEmployee(updateId, newEmail);

                break;

            case 5:

                System.out.print("Enter Employee ID : ");
                int id1 = sc.nextInt();
                sc.nextLine();

                System.out.print("Enter New Name : ");
                String newName = sc.nextLine();

                System.out.print("Enter New Email : ");
                String mail = sc.nextLine();

                System.out.print("Enter New Salary : ");
                double sal = sc.nextDouble();
                sc.nextLine();

                System.out.print("Enter New City : ");
                String newCity = sc.nextLine();

                dao.updateMultipleDetails(
                        id1,
                        newName,
                        mail,
                        sal,
                        newCity);

                break;

            case 6:

                System.out.print("Enter Employee ID : ");
                int deleteId = sc.nextInt();

                dao.deleteEmployee(deleteId);

                break;

            case 7:

                dao.viewEmployeeWithDepartment();

                break;

            case 8:

                System.out.print("Enter Department ID : ");
                int departmentId = sc.nextInt();

                dao.viewEmployeesByDepartment(departmentId);

                break;

            case 9:

                System.out.println("Thank You !");
                sc.close();
                System.exit(0);

            default:

                System.out.println("Invalid Choice !");
            }
        }
    }
}