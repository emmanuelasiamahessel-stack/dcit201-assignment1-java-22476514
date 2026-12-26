// Name: Emmanuel Asiamah Essel | Student ID: 22476514 | Question 3
public class Payroll {
    public static double totalPayroll(Employee[] staff) {
        double total = 0.0;
        for (int i = 0; i < staff.length; i++) {
            total = total + staff[i].calculatePay();
        }
        return total;
    }

    public static double calculateBonus(Employee e) {
        return e.calculatePay() * 0.10;
    }

    public static double calculateBonus(Employee e, double percent) {
        return e.calculatePay() * (percent / 100.0);
    }

    public static String describe(Employee e) {
        if (e instanceof HourlyEmployee) {
            HourlyEmployee h = (HourlyEmployee) e;
            return h.getName() + " worked " + h.getHoursWorked() + " hours.";
        } else if (e instanceof CommissionEmployee) {
            CommissionEmployee c = (CommissionEmployee) e;
            return String.format("%s made GHS %.2f in sales.", c.getName(), c.getSalesTotal());
        } else {
            return e.getName() + " is on a fixed amount.";
        }
    }
}
