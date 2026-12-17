
// Name: Marilyn Dziedzorm Ayitey
// Student ID: 22465498
// Question 3: Polymorphism

public class Payroll {

    public static double totalPayroll(Employee[] staff) {
        double total = 0;

        for (Employee employee : staff) {
            total += employee.calculatePay();
        }

        return total;
    }

    public static double calculateBonus(Employee employee) {
        return employee.calculatePay() * 0.10;
    }

    public static double calculateBonus(Employee employee,
                                        double percent) {
        return employee.calculatePay() * percent / 100;
    }

    public static String describe(Employee employee) {

        if (employee instanceof HourlyEmployee) {
            HourlyEmployee hourly = (HourlyEmployee) employee;
            return employee.getName()
                    + " works as an hourly employee.";
        }

        if (employee instanceof CommissionEmployee) {
            CommissionEmployee commission =
                    (CommissionEmployee) employee;

            return employee.getName()
                    + " has sales totalling GHS "
                    + String.format("%.2f", commission.getSalesTotal());
        }

        if (employee instanceof Intern) {
            return employee.getName()
                    + " receives a fixed stipend of GHS 1200.00";
        }

        return employee.getName() + " is a salaried employee.";
    }
}
