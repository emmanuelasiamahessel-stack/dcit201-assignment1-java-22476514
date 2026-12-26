// Name: Emmanuel Asiamah Essel | Student ID: 22476514 | Question 3
public class CommissionEmployee extends Employee {
    private double salesTotal;
    private double commissionRate;

    public CommissionEmployee(String name, String staffId, double baseSalary, double salesTotal, double commissionRate) {
        super(name, staffId, baseSalary);
        this.salesTotal = salesTotal;
        this.commissionRate = commissionRate;
    }

    public double getSalesTotal() {
        return salesTotal;
    }

    @Override
    public double calculatePay() {
        double commission = salesTotal * commissionRate;
        return super.calculatePay() + commission;
    }

    @Override
    public String getRole() {
        return "Commission";
    }
}
