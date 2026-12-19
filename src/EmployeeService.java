import java.util.ArrayList;
import java.util.HashSet;
import java.util.Comparator;
import java.util.List;


public class EmployeeService {

    private ArrayList<Employee> employee= new ArrayList<>();

    private HashSet<Integer> employeeIds = new HashSet<>();

    private List<Employee> employees = new ArrayList<>();


    public void addEmployee(Employee employee){
        if (employeeIds.contains(employee.getId())) {
            System.out.println("Employee ID aready exists");
            return;
        }
        if (employee.getSalary() < 0){
            System.out.println("Salary cannot be negative ");
            return;

        }
        employees.add(employee);
        employeeIds.add(employee.getId());

        System.out.println(" Employee added successfully");
    }
    public void viewEmployees() {

        if( employee.isEmpty()){
            System.out.println("No employees found");
            return;
        }
        for (Employee employee : employees) {
            employee.display();
        }
    }
       public void searchEmployee(int id) {
        for ( Employee employee : employees){
            if (employee.getId()== id) {
            employee.display();
            return;
            }
        }
        System.out.println(" Employee not found");
       }
       public void updateEmployee(int id, String name , String email, String department , double salary, String contact){
        for (Employee employee : employees) {
            if (employee.getId()==id){
            if(salary<0){
                System.out.println("Salary cannot be negative");
                return;
            }
                employee.setName(name);
                employee.setEmail(email);
                employee.setDepartment(department);
                employee.setSalary(salary);
                employee.setContact(contact);

                System.out.println("Employee updated successfully!");
                return;
            }
        }

           System.out.println("Employee not found!");
       }

    // 5. Delete Employee
    public void deleteEmployee(int id) {
        for (Employee employee : employees) {
            if (employee.getId() == id) {
                employees.remove(employee);
                employeeIds.remove(id);

                System.out.println("Employee deleted successfully!");
                return;
            }
        }

        System.out.println("Employee not found!");
    }

    // 6. Search By Department
    public void searchByDepartment(String department) {
        boolean found = false;

        for (Employee employee : employees) {
            if (employee.getDepartment().equalsIgnoreCase(department)) {
                employee.display();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No employees found in this department!");
        }
    }

    // 7. Highest Salary Employee
    public void highestSalaryEmployee() {
        if (employees.isEmpty()) {
            System.out.println("No employees found!");
            return;
        }

        Employee highest = employees.stream()
                .max(Comparator.comparingDouble(Employee::getSalary))
                .orElse(null);

        if (highest != null) {
            highest.display();
        }
    }

    // 8. Sort Employees By Salary
    public void sortEmployeesBySalary() {
        if (employees.isEmpty()) {
            System.out.println("No employees found!");
            return;
        }

        employees.stream()
                .sorted(Comparator.comparingDouble(Employee::getSalary))
                .forEach(Employee::display);
    }

    // 9. Employee Count
    public void employeeCount() {
        System.out.println("Total Employees: " + employees.size());
    }
}

