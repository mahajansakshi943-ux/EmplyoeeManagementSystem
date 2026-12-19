import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);
    static EmployeeService service = new EmployeeService();

    // Read integer safely
    public static int readInt(String message) {
        while (true) {
            try {
                System.out.print(message);
                return Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid integer!");
            }
        }
    }

    // Read double safely
    public static double readDouble(String message) {
        while (true) {
            try {
                System.out.print(message);
                return Double.parseDouble(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number!");
            }
        }
    }

    // Accept Employee Details
    public static Employee getEmployeeDetails(int id) {
        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Email: ");
        String email = sc.nextLine();

        System.out.print("Enter Department: ");
        String department = sc.nextLine();

        double salary = readDouble("Enter Salary: ");

        System.out.print("Enter Contact: ");
        String contact = sc.nextLine();

        return new Employee(
                id, name, email, department, salary, contact
        );
    }

    // Main Menu
    public static void main(String[] args) {
        int choice;

        do {
            System.out.println("\n==========================================");
            System.out.println("        EMPLOYEE MANAGEMENT SYSTEM");
            System.out.println("==========================================");

            System.out.println("1. Add Employee");
            System.out.println("2. View All Employees");
            System.out.println("3. Search Employee By ID");
            System.out.println("4. Update Employee");
            System.out.println("5. Delete Employee");
            System.out.println("6. Search By Department");
            System.out.println("7. Highest Salary Employee");
            System.out.println("8. Sort Employees By Salary");
            System.out.println("9. Employee Count");
            System.out.println("10. Exit");

            choice = readInt("Enter Your Choice: ");

            switch (choice) {
                case 1:
                    int id = readInt("Enter Employee ID: ");
                    Employee employee = getEmployeeDetails(id);
                    service.addEmployee(employee);
                    break;

                case 2:
                    service.viewEmployees();
                    break;

                case 3:
                    int searchId = readInt("Enter Employee ID: ");
                    service.searchEmployee(searchId);
                    break;

                case 4:
                    int updateId = readInt("Enter Employee ID: ");
                    Employee updatedEmployee = getEmployeeDetails(updateId);
                    service.updateEmployee(
                            updateId,
                            updatedEmployee.getName(),
                            updatedEmployee.getEmail(),
                            updatedEmployee.getDepartment(),
                            updatedEmployee.getSalary(),
                            updatedEmployee.getContact()
                    );
                    break;

                case 5:
                    int deleteId = readInt("Enter Employee ID: ");
                    service.deleteEmployee(deleteId);
                    break;

                case 6:
                    System.out.print("Enter Department: ");
                    String department = sc.nextLine();
                    service.searchByDepartment(department);
                    break;

                case 7:
                    service.highestSalaryEmployee();
                    break;

                case 8:
                    service.sortEmployeesBySalary();
                    break;

                case 9:
                    service.employeeCount();
                    break;

                case 10:
                    System.out.println("Thank you for using the application!");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 10);

        sc.close();
    }
}
