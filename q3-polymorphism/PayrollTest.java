// Name: Emmanuel Asiamah Essel | Student ID: 22476514 | Question 3
public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = new Employee[4];
        staff[0] = new Employee("Abena Osei", "EMP001", 4500.0);
        staff[1] = new HourlyEmployee("Kofi Mensah", "EMP002", 25.0, 170.0);
        staff[2] = new CommissionEmployee("Yaw Asante", "EMP003", 2000.0, 30000.0, 0.05);
        staff[3] = new Intern("Esi Appiah", "EMP004");

        System.out.println("--- Staff List ---");
        for (int i = 0; i < staff.length; i++) {
            System.out.println(staff[i]);
        }

        System.out.printf("%nTotal Payroll: GHS %.2f%n", Payroll.totalPayroll(staff));
        System.out.printf("Default Bonus (10%%) for %s: GHS %.2f%n", staff[0].getName(), Payroll.calculateBonus(staff[0]));
        System.out.printf("Custom Bonus (15%%) for %s: GHS %.2f%n", staff[0].getName(), Payroll.calculateBonus(staff[0], 15.0));

        System.out.println("\n--- Descriptions ---");
        for (int i = 0; i < staff.length; i++) {
            System.out.println(Payroll.describe(staff[i]));
        }
    }
}
