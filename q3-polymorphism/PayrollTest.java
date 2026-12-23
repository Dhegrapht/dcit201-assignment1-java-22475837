// ADJEI DEGRAFT - 22475837 - Question 3

public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = new Employee[4];
        staff[0] = new Employee("Kofi Owusu", "E001", 3500);
        staff[1] = new HourlyEmployee("Abena Serwaa", "E002", 25.0, 180);
        staff[2] = new CommissionEmployee("Yaw Darko", "E003", 1500, 20000, 0.05);
        staff[3] = new Intern("Efua Asante", "E004");

        for (Employee e : staff) {
            System.out.println(e);
        }

        System.out.println();
        System.out.println("Total payroll: GHS " + String.format("%.2f", Payroll.totalPayroll(staff)));
        System.out.println("Bonus (default 10%) for " + staff[1].getName() + ": GHS " + String.format("%.2f", Payroll.calculateBonus(staff[1])));
        System.out.println("Bonus (15%) for " + staff[1].getName() + ": GHS " + String.format("%.2f", Payroll.calculateBonus(staff[1], 15)));

        System.out.println();
        for (Employee e : staff) {
            System.out.println(Payroll.describe(e));
        }
    }
}
