
import java.util.*;

public class Employee {

    int id;
    String name;
    double salary;

    // Constructor
    Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of Employees: ");
        int num = input.nextInt();
        input.nextLine();
		

        Employee[] Employees = new Employee[num];
        double totalSalary = 0;

        for (int i = 0; i < num; i++) {

            System.out.print("\nEnter name of Employee: ");
            String name = input.nextLine();

            System.out.print("Enter id of Employee: ");
            int id = input.nextInt();

            System.out.print("Enter salary of Employee: ");
            double salary = input.nextDouble();
            input.nextLine();

            Employees[i] = new Employee(id, name, salary);

            totalSalary += salary;
        }

        double avgSalary = totalSalary / num;

        for (int i = 0; i < num; i++) {

            System.out.println("\nID: " + Employees[i].id);
            System.out.println("Name: " + Employees[i].name);
            System.out.println("Salary: " + Employees[i].salary);
			
        }

        System.out.println("\nAverage Salary: " + avgSalary);

        input.close();
    }
}
