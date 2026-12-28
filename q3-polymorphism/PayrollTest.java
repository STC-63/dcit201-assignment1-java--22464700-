// Name: Twum Caleb Samuel
// Student ID: 22464700
// Question: Q3-Polymorphism

public class PayrollTest {

    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Ama Mensah", "S001", 3000),
            new HourlyEmployee("Kofi Boateng", "H002", 10, 170),
            new CommissionEmployee("Esi Owusu", "C003", 1000, 20000, 0.05),
            new Intern("Yaw Asante", "I004")
        };

        for (Employee e : staff) {
            System.out.println(e);
        }

        System.out.println("Total payroll: GHS "
                + String.format("%.2f", Payroll.totalPayroll(staff)));

        System.out.println("Default bonus: GHS "
                + String.format("%.2f", Payroll.calculateBonus(staff[0])));
        System.out.println("15% bonus: GHS "
                + String.format("%.2f", Payroll.calculateBonus(staff[0], 15)));

        for (Employee e : staff) {
            System.out.println(Payroll.describe(e));
        }
    }
}