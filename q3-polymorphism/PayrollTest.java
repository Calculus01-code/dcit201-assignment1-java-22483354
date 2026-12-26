
/*
 * Name: Ofei Alexander Kwasi
 * Student ID: 22483354
 * Question 3: Polymorphism
 */

public class PayrollTest {

    public static void main(String[] args) {

        // Create one employee of each type
        Employee employee1 = new Employee(
            "Kwame Mensah", "ST001", 5000
        );

        Employee employee2 = new HourlyEmployee(
            "Ama Serwaa", "ST002", 20, 180
        );

        Employee employee3 = new CommissionEmployee(
            "Kofi Asare", "ST003", 3000, 50000, 0.05
        );

        Employee employee4 = new Intern(
            "Abena Owusu", "ST004"
        );

        // Store all employees in one Employee array
        Employee[] staff = {
            employee1,
            employee2,
            employee3,
            employee4
        };

        System.out.println("======================================");
        System.out.println("       STAFF PAYROLL SYSTEM");
        System.out.println("======================================");

        // Print each employee's details
        System.out.println("\nEMPLOYEE DETAILS:");

        for (Employee employee : staff) {
            System.out.println(employee);
        }

        // Print total payroll
        System.out.println("\nTOTAL PAYROLL:");

        System.out.printf(
            "GHS %.2f%n",
            Payroll.totalPayroll(staff)
        );

        // Test both bonus methods
        System.out.println("\nBONUS CALCULATIONS:");

        System.out.printf(
            "10%% Bonus for %s: GHS %.2f%n",
            employee1.getName(),
            Payroll.calculateBonus(employee1)
        );

        System.out.printf(
            "15%% Bonus for %s: GHS %.2f%n",
            employee2.getName(),
            Payroll.calculateBonus(employee2, 15)
        );

        // Describe every employee
        System.out.println("\nEMPLOYEE DESCRIPTIONS:");

        for (Employee employee : staff) {
            System.out.println(Payroll.describe(employee));
        }

        System.out.println("\n======================================");
        System.out.println("       END OF PAYROLL REPORT");
        System.out.println("======================================");
    }
}
