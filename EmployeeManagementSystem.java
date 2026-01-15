import java.util.Scanner;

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

    public int getId() { return id; }
    public String getDepartment() { return department; }
    public void setName(String name) { this.name = name; }
    public void setDepartment(String department) { this.department = department; }
    public void setSalary(double salary) { this.salary = salary; }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Employee employee = (Employee) obj;
        return id == employee.id;
    }

    @Override
    public String toString() {
        return "Employee[ID=" + id + ", Name=" + name + ", Department=" + department + ", Salary=" + salary + "]";
    }
}

public class EmployeeManagementSystem {
    private static Employee[] employees = new Employee[20];
    private static int count = 0;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("\nWelcome to Employee Management System");
            System.out.println("1. Add Employee\n2. Display All Employees\n3. Update Employee\n4. Delete Employee\n5. Search Employee by ID\n6. Count Employees by Department\n7. Exit");
            System.out.print("\nChoose an option: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter Employee ID: ");
                    int id = sc.nextInt();
                    sc.nextLine(); 
                    if (findEmployeeIndex(id) != -1) {
                        System.out.println("Employee with ID " + id + " already exists! Cannot add duplicate.");
                        break;
                    }
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Department: ");
                    String dept = sc.nextLine();
                    System.out.print("Enter Salary: ");
                    double salary = sc.nextDouble();
                    employees[count++] = new Employee(id, name, dept, salary);
                    System.out.println("Employee added successfully!");
                    displayAll();
                    break;

                case 2:
                    displayAll();
                    break;

                case 3:
                    System.out.print("Enter ID to update: ");
                    int upId = sc.nextInt();
                    int idx = findEmployeeIndex(upId);
                    if (idx != -1) {
                        sc.nextLine();
                        System.out.print("Enter New Name: ");
                        employees[idx].setName(sc.nextLine());
                        System.out.print("Enter New Department: ");
                        employees[idx].setDepartment(sc.nextLine());
                        System.out.print("Enter New Salary: ");
                        employees[idx].setSalary(sc.nextDouble());
                        System.out.println("Update successful!");
                    } else {
                        System.out.println("Employee not found.");
                    }
                    break;

                case 4:
                    System.out.print("Enter ID to delete: ");
                    int delId = sc.nextInt();
                    int delIdx = findEmployeeIndex(delId);
                    if (delIdx != -1) {
                        for (int i = delIdx; i < count - 1; i++) {
                            employees[i] = employees[i + 1];
                        }
                        employees[--count] = null;
                        System.out.println("Employee deleted.");
                    } else {
                        System.out.println("Employee not found.");
                    }
                    break;

                case 5:
                    System.out.print("Enter Employee ID to search: ");
                    int sId = sc.nextInt();
                    int sIdx = findEmployeeIndex(sId);
                    if (sIdx != -1) {
                        System.out.println("Found Employee:\n" + employees[sIdx]);
                    } else {
                        System.out.println("Employee not found.");
                    }
                    break;

                case 6:
                    sc.nextLine();
                    System.out.print("Enter department to count: ");
                    String dName = sc.nextLine();
                    int dCount = 0;
                    for (int i = 0; i < count; i++) {
                        if (employees[i].getDepartment().equalsIgnoreCase(dName)) dCount++;
                    }
                    System.out.println("Number of employees in " + dName + ": " + dCount);
                    break;

                case 7:
                    System.exit(0);
            }
        }
    }

    private static int findEmployeeIndex(int id) {
        for (int i = 0; i < count; i++) {
            if (employees[i].getId() == id) return i;
        }
        return -1;
    }

    private static void displayAll() {
        if (count == 0) System.out.println("No employees to display.");
        else {
            System.out.println("\nCurrent Employees:");
            for (int i = 0; i < count; i++) {
                System.out.println((i + 1) + ". " + employees[i]);
            }
        }
    }
}
