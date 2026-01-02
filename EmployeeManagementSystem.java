package HCLTraining.miniProject2;
import java.io.*;
import java.util.*;

/* ================= Employee Class ================= */
class Employee {
    int id;
    String name;
    String department;
    double salary;

    Employee(int id, String name, String department, double salary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    @Override
    public String toString() {
        return id + "," + name + "," + department + "," + salary;
    }
}

/* ================= Main Class ================= */
public class EmployeeManagementSystem {

    static ArrayList<Employee> employees = new ArrayList<>();
    static final String FILE_NAME = "employees.txt";
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        loadFromFile();

        if (!login()) {
            System.out.println("❌ Login Failed. Exiting...");
            return;
        }

        int choice;
        do {
            System.out.println("\n===== Employee Management System =====");
            System.out.println("1. Add Employee");
            System.out.println("2. Display All Employees");
            System.out.println("3. Search Employee by ID");
            System.out.println("4. Update Employee Salary");
            System.out.println("5. Delete Employee");
            System.out.println("6. Display Sorted Employees");
            System.out.println("7. Display Departments");
            System.out.println("8. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1 -> addEmployee();
                case 2 -> displayEmployees();
                case 3 -> searchEmployee();
                case 4 -> updateSalary();
                case 5 -> deleteEmployee();
                case 6 -> sortEmployees();
                case 7 -> displayDepartments();
                case 8 -> System.out.println("✅ Exiting System...");
                default -> System.out.println("❌ Invalid Choice");
            }
        } while (choice != 8);
    }

    /* ================= Login System ================= */
    static boolean login() {
        System.out.print("Enter Username: ");
        String user = sc.next();
        System.out.print("Enter Password: ");
        String pass = sc.next();

        return user.equals("admin") && pass.equals("admin123");
    }

    /* ================= Add Employee ================= */
    static void addEmployee() {
        try {
            System.out.print("Enter ID: ");
            int id = sc.nextInt();

            for (Employee e : employees) {
                if (e.id == id)
                    throw new Exception("Employee ID must be unique!");
            }

            sc.nextLine();
            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Department: ");
            String dept = sc.nextLine();
            if (dept.isEmpty())
                throw new Exception("Department cannot be empty!");

            System.out.print("Enter Salary: ");
            double salary = sc.nextDouble();
            if (salary <= 0)
                throw new Exception("Salary must be positive!");

            employees.add(new Employee(id, name, dept, salary));
            saveToFile();
            System.out.println("✅ Employee Added Successfully");

        } catch (Exception e) {
            System.out.println("❌ Error: " + e.getMessage());
        }
    }

    /* ================= Display Employees ================= */
    static void displayEmployees() {
        if (employees.isEmpty()) {
            System.out.println("⚠ No Employees Found");
            return;
        }
        employees.forEach(e ->
            System.out.println(e.id + " | " + e.name + " | " + e.department + " | " + e.salary)
        );
    }

    /* ================= Search Employee ================= */
    static void searchEmployee() {
        System.out.print("Enter Employee ID: ");
        int id = sc.nextInt();

        for (Employee e : employees) {
            if (e.id == id) {
                System.out.println("Found: " + e.name + ", " + e.department + ", " + e.salary);
                return;
            }
        }
        System.out.println("❌ Employee Not Found");
    }

    /* ================= Update Salary ================= */
    static void updateSalary() {
        try {
            System.out.print("Enter Employee ID: ");
            int id = sc.nextInt();

            for (Employee e : employees) {
                if (e.id == id) {
                    System.out.print("Enter New Salary: ");
                    double salary = sc.nextDouble();
                    if (salary <= 0)
                        throw new Exception("Salary must be positive!");

                    e.salary = salary;
                    saveToFile();
                    System.out.println("✅ Salary Updated");
                    return;
                }
            }
            System.out.println("❌ Employee Not Found");

        } catch (Exception e) {
            System.out.println("❌ Error: " + e.getMessage());
        }
    }

    /* ================= Delete Employee ================= */
    static void deleteEmployee() {
        System.out.print("Enter Employee ID: ");
        int id = sc.nextInt();

        Iterator<Employee> it = employees.iterator();
        while (it.hasNext()) {
            if (it.next().id == id) {
                it.remove();
                saveToFile();
                System.out.println("✅ Employee Deleted");
                return;
            }
        }
        System.out.println("❌ Employee Not Found");
    }

    /* ================= Sort Employees ================= */
    static void sortEmployees() {
        employees.sort(Comparator.comparing(e -> e.name));
        displayEmployees();
    }

    /* ================= Display Departments ================= */
    static void displayDepartments() {
        Set<String> departments = new HashSet<>();
        for (Employee e : employees) {
            departments.add(e.department);
        }
        System.out.println("Departments:");
        departments.forEach(System.out::println);
    }

    /* ================= File Handling ================= */
    static void saveToFile() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(FILE_NAME))) {
            for (Employee e : employees) {
                pw.println(e);
            }
        } catch (IOException e) {
            System.out.println("❌ File Write Error");
        }
    }

    static void loadFromFile() {
        File file = new File(FILE_NAME);
        if (!file.exists()) return;

        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                employees.add(new Employee(
                        Integer.parseInt(data[0]),
                        data[1],
                        data[2],
                        Double.parseDouble(data[3])
                ));
            }
        } catch (Exception e) {
            System.out.println("❌ File Read Error");
        }
    }
}


