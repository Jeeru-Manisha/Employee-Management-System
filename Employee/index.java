import java.util.*;
import java.util.stream.Collectors;

/* =========================
   Employee Class
   ========================= */
class Employee {
    private int id;
    private String name;
    private String department;
    private double salary;

    public Employee(int id, String name, String department, double salary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    // Getters & Setters
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public double getSalary() {
        return salary;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public void display() {
        System.out.println(
            "ID: " + id +
            ", Name: " + name +
            ", Department: " + department +
            ", Salary: " + salary
        );
    }
}

/* =========================
   Employee Manager Class
   ========================= */
class EmployeeManager {
    private List<Employee> employees = new ArrayList<>();

    // Add employee
    public void addEmployee(Employee emp) {
        employees.add(emp);
        System.out.println("Employee added successfully.");
    }

    // Remove employee
    public void removeEmployee(int id) {
        boolean removed = employees.removeIf(emp -> emp.getId() == id);
        System.out.println(removed ? "Employee removed." : "Employee not found.");
    }

    // Update employee
    public void updateEmployee(int id, String name, String department, double salary) {
        employees.stream()
                .filter(emp -> emp.getId() == id)
                .findFirst()
                .ifPresentOrElse(emp -> {
                    emp.setName(name);
                    emp.setDepartment(department);
                    emp.setSalary(salary);
                    System.out.println("Employee updated.");
                }, () -> System.out.println("Employee not found."));
    }

    // Search by ID
    public void searchById(int id) {
        employees.stream()
                .filter(emp -> emp.getId() == id)
                .forEach(Employee::display);
    }

    // Search by Department
    public void searchByDepartment(String department) {
        List<Employee> result = employees.stream()
                .filter(emp -> emp.getDepartment().equalsIgnoreCase(department))
                .collect(Collectors.toList());

        if (result.isEmpty()) {
            System.out.println("No employees found.");
        } else {
            result.forEach(Employee::display);
        }
    }

    // Sort by Salary
    public void sortBySalary() {
        employees.stream()
                .sorted(Comparator.comparingDouble(Employee::getSalary))
                .forEach(Employee::display);
    }

    // Sort by Name
    public void sortByName() {
        employees.stream()
                .sorted(Comparator.comparing(Employee::getName))
                .forEach(Employee::display);
    }

    // Display all employees
    public void displayAll() {
        if (employees.isEmpty()) {
            System.out.println("No employees available.");
        } else {
            employees.forEach(Employee::display);
        }
    }
}

/* =========================
   Main Class
   ========================= */
public class EmployeeManagementSystem {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        EmployeeManager manager = new EmployeeManager();
        int choice;

        do {
            System.out.println("\n--- Employee Management Menu ---");
            System.out.println("1. Add Employee");
            System.out.println("2. Remove Employee");
            System.out.println("3. Update Employee");
            System.out.println("4. Search Employee by ID");
            System.out.println("5. Search Employees by Department");
            System.out.println("6. Sort Employees by Salary");
            System.out.println("7. Sort Employees by Name");
            System.out.println("8. Display All Employees");
            System.out.println("9. Exit");
            System.out.print("Enter choice: ");

            choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter ID: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Enter Name: ");
                    String name = scanner.nextLine();

                    System.out.print("Enter Department: ");
                    String dept = scanner.nextLine();

                    System.out.print("Enter Salary: ");
                    double salary = scanner.nextDouble();

                    manager.addEmployee(new Employee(id, name, dept, salary));
                    break;

                case 2:
                    System.out.print("Enter ID to remove: ");
                    manager.removeEmployee(scanner.nextInt());
                    break;

                case 3:
                    System.out.print("Enter ID to update: ");
                    id = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Enter New Name: ");
                    name = scanner.nextLine();

                    System.out.print("Enter New Department: ");
                    dept = scanner.nextLine();

                    System.out.print("Enter New Salary: ");
                    salary = scanner.nextDouble();

                    manager.updateEmployee(id, name, dept, salary);
                    break;

                case 4:
                    System.out.print("Enter ID: ");
                    manager.searchById(scanner.nextInt());
                    break;

                case 5:
                    scanner.nextLine();
                    System.out.print("Enter Department: ");
                    manager.searchByDepartment(scanner.nextLine());
                    break;

                case 6:
                    manager.sortBySalary();
                    break;

                case 7:
                    manager.sortByName();
                    break;

                case 8:
                    manager.displayAll();
                    break;

                case 9:
                    System.out.println("Exiting Employee Management System...");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 9);

        scanner.close();
    }
}
