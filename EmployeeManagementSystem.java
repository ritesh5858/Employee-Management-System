

import java.util.*;

public class EmployeeManagementSystem {

    private static ArrayList<Employee> employeeList = new ArrayList<Employee>();
    private static Random random = new Random(); 

    public static void main(String[] args) { 
        Scanner scanner = new Scanner(System.in);
 //  The scanner object is now declared globally in the class and initialized once, rather than inside 
 //  individual methods, making the code more efficient.
         
        
        while (true) { 
            System.out.println("\nEmployee Management System");
            System.out.println("1. Add Employee");
            System.out.println("2. Display Employees");
            System.out.println("3. Delete Employee");
            System.out.println("4. Search Employee by ID");
            System.out.println("5. Search Employee by Name");
            System.out.println("6. Exit");
            System.out.print("Choose an option: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); 

            switch (choice) {  
                case 1: 
                    addEmployee(scanner);
                    break;
                case 2:                                   
                    displayEmployees();
                    break;  
                case 3:
                    deleteEmployee(scanner); 
                    break; 
                case 4:
                    searchEmployeeId(scanner);
                    break;
                case 5:
                	searchEmployeeByName(scanner);
                	break;
                case 6: 
                    System.out.println("Exiting...");
                    return;
                default: 
                    System.out.println("Invalid option! Please try again.");
            }
        }
    }

    
    private static void addEmployee(Scanner scanner) {
        System.out.print("Enter employee name: ");
        String name = scanner.nextLine();

        System.out.print("Enter employee department: ");
        String department = scanner.nextLine();

        System.out.print("Enter employee salary: ");
        double salary = scanner.nextDouble();

        int id = generateRandomId(); 

        Employee newEmployee = new Employee(id, name, department, salary);
        employeeList.add(newEmployee);
        System.out.println("Employee added successfully!");
    }

    
    private static void displayEmployees() {
        if (employeeList.isEmpty()) {  
            System.out.println("No employees available.");
        } else {
            System.out.println("Employee List:");
            for (Employee employee : employeeList) { 
                System.out.println(employee);
            } 
        }
    }

    // Delete employee by ID
    private static void deleteEmployee(Scanner scanner) {
        System.out.print("Enter employee ID to delete: ");
        int id = scanner.nextInt();

        boolean found = false;
        Iterator<Employee> iterator = employeeList.iterator();
        while (iterator.hasNext() ) { 
            Employee employee = iterator.next();
            if (employee.getId() == id) {
                iterator.remove(); 
                System.out.println("Employee deleted successfully!");
                found = true;
                break;
            }
        }  

        if (!found) {
            System.out.println("Employee with ID " + id + " not found.");
        }
    }

    
    private static void searchEmployeeId(Scanner scanner) {
        System.out.print("Enter employee ID to search: "); 
        int id = scanner.nextInt();

        boolean found = false;
        for (Employee employee : employeeList) {
            if (employee.getId() == id) {
                System.out.println("Employee found: " + employee);
                found = true;
                break; 
            } 
        }
 
        if (!found) {
            System.out.println("Employee with ID " + id + " not found.");
        }
    }

    private static void searchEmployeeByName(Scanner scanner) {
        System.out.print("Enter employee name to search: ");
        String name = scanner.nextLine().toLowerCase(); // Convert to lowercase for case-insensitive search

        boolean found = false;
        for (Employee employee : employeeList) {
            if (employee.getName().toLowerCase().contains(name)) {
                System.out.println("Employee found: " + employee);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No employee with the name \"" + name + "\" found.");
        }
    }
  
    private static int generateRandomId() {
    	return random.nextInt(100000)+1;
    }
    }
    /*
    private static int generateRandomId() {
        return random.nextInt(1000000) + 1;  
    }
}
*/