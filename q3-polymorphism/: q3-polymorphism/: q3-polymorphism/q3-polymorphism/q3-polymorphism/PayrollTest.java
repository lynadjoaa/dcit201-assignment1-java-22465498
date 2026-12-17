
// Name: Marilyn Dziedzorm Ayitey
// Student ID: 22465498
// Question 3: Polymorphism

public class PayrollTest {

    public static void main(String[] args) {

        Employee[] staff = {
            new Employee("Ama Mensah", "EMP001", 5000),

            new HourlyEmployee("Kofi Asare", "EMP002",
                               25, 180),

            new CommissionEmployee("Abena Owusu", "EMP003",
                                   3000, 20000, 0.10),

            new Intern("Yaw Boateng", "EMP004")
        };

        System.out.println("EMPLOYEE PAYROLL");
        System.out.println("==============================");

        for (Employee employee : staff) {
            System.out.println(employee);
            System.out.println(Payroll.describe(employee));
            System.out.println("------------------------------");
        }

        System.out.printf("Total Payroll: GHS %.2f%n",
                Payroll.totalPayroll(staff));

        System.out.printf("Default 10%% Bonus: GHS %.2f%n",
                Payroll.calculateBonus(staff[0]));

        System.out.printf("Custom 15%% Bonus: GHS %.2f%n",
                Payroll.calculateBonus(staff[1], 15));
    }
}
