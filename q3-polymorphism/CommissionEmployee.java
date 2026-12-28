// Name: Twum Caleb Samuel
// Student ID: 22464700
// Question: Q3-Polymorphism

class Employee {
    private final double baseSalary;

    public Employee(String name, String staffId, double baseSalary) {
        this.baseSalary = baseSalary;
    }

    public double calculatePay() {
        return baseSalary;
    }
}

public class CommissionEmployee extends Employee {

    private double salesTotal;
    private double commissionRate;

    public CommissionEmployee(String name, String staffId, double baseSalary,
                              double salesTotal, double commissionRate) {
        super(name, staffId, baseSalary);
        this.salesTotal = salesTotal;
        this.commissionRate = commissionRate;
    }

    public double getSalesTotal() {
        return salesTotal;
    }

    public double calculatePay() {
        return super.calculatePay() + salesTotal * commissionRate;
    }

    public String getRole() {
        return "Commission";
    }
}