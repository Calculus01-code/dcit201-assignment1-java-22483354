
/*
 * Name: Ofei Alexander Kwasi
 * Student ID: 22483354
 * Question 3: Polymorphism
 */

public class Payroll {

    // Calculate the total payroll for all employees
    public static double totalPayroll(Employee[] staff) {
        double total = 0;

        for (Employee employee : staff) {
            total += employee.calculatePay();
        }

        return total;
    }

    // Calculate a 10% bonus
    public static double calculateBonus(Employee e) {
        return e.calculatePay() * 0.10;
    }

    // Calculate a bonus using a specified percentage
    public static double calculateBonus(Employee e, double percent) {
        return e.calculatePay() * (percent / 100.0);
    }

    // Describe each employee using pattern matching
    public static String describe(Employee e) {

        if (e instanceof HourlyEmployee hourly) {
            return e.getName() + " worked "
                    + hourly.getHoursWorked() + " hours.";
        }

        else if (e instanceof CommissionEmployee commission) {
            return e.getName() + " made sales worth GHS "
                    + String.format("%.2f", commission.getSalesTotal())
                    + ".";
        }

        else {
            return e.getName() + " is on a fixed amount of GHS "
                    + String.format("%.2f", e.calculatePay()) + ".";
        }
    }
}
