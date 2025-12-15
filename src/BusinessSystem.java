import java.util.ArrayList;

public class BusinessSystem {

    public static void main(String[] args) {

        ArrayList<Employee> employees = new ArrayList<>();

        employees.add(new Manager(1, "hEBA", 2000, 3000));
        employees.add(new SalesPerson(2, "HASSAN", 5000, 1000));
        employees.add(new Intern(3, "Omar", 0));

        for (Employee emp : employees) {
            emp.displayInfo();
            System.out.println("Total Salary: " + emp.calculateSalary());

            if (emp instanceof Manager) {
                System.out.println("Role: Manager");
            } else if (emp instanceof SalesPerson) {
                System.out.println("Role: Sales Person");
            } else if (emp instanceof Intern) {
                System.out.println("Role: Intern");
            }

        }
    }
}
