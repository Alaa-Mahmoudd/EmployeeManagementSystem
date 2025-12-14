//package JavaAssignment;
//
//public class BusinessSystem {
//
//    public static void main(String[] args) {
//
//        Employee[] employees = new Employee[3];
//        employees[0] = new Manager(1, "Alaa", 5000, 2000);
//        employees[1] = new SalesPerson(2, "Ali", 4000, 1500);
//        employees[2] = new Intern(3, "Sara", 0);
//        for (int i = 0; i < employees.length; i++) {
//            Employee emp = employees[i];
//            emp.displayInfo();
//            System.out.println("------------------------------------------------------");
//        }
//
//    }
//
//}
// Bouns Questions :
package JavaAssignment;
import java.util.ArrayList;
import java.util.Scanner;

public class BusinessSystem {

    public static void main(String[] args) {
        ArrayList<Employee> employees = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        boolean exit = false;

        while (!exit) {
            System.out.println(" Employee Menu : ");
            System.out.println("1. Add a new employee");
            System.out.println("2. View all employees");
            System.out.println("3. View total payroll");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine();
            switch (choice) {
                case 1:
                    System.out.print("Enter type (Manager/SalesPerson/Intern): ");
                    String type = sc.nextLine();
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Base Salary: ");
                    double baseSalary = sc.nextDouble();
                    sc.nextLine();

                    if (type.equalsIgnoreCase("Manager")) {
                        System.out.print("Enter Bonus: ");
                        double bonus = sc.nextDouble();
                        sc.nextLine();
                        employees.add(new Manager(id, name, baseSalary, bonus));
                    } else if (type.equalsIgnoreCase("SalesPerson")) {
                        System.out.print("Enter Commission: ");
                        double commission = sc.nextDouble();
                        sc.nextLine();
                        employees.add(new SalesPerson(id, name, baseSalary, commission));
                    } else if (type.equalsIgnoreCase("Intern")) {
                        employees.add(new Intern(id, name, baseSalary));
                    } else {
                        System.out.println("Invalid type!");
                    }
                    System.out.println("Employee added successfully!");
                    break;

                case 2:
                    for (Employee emp : employees) {
                        emp.displayInfo();
                        if (emp instanceof Manager) System.out.println("Role: Manager");
                        else if (emp instanceof SalesPerson) System.out.println("Role: SalesPerson");
                        else if (emp instanceof Intern) System.out.println("Role: Intern");
                        else System.out.println("Role: Employee");
                        System.out.println("----------------------");
                    }
                    System.out.println("Total Employees: " + Employee.getEmployeeCount());
                    break;

                case 3:
                    double totalPayroll = 0;
                    for (Employee emp : employees) {
                        totalPayroll += emp.calculateSalary();
                    }
                    System.out.println("Total Payroll: " + totalPayroll);
                    break;

                case 4:
                    exit = true;
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }
        }
        sc.close();
    }
}
