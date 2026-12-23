// ADJEI DEGRAFT - 22475837 - Question 3

public class Payroll {

    public static double totalPayroll(Employee[] staff) {
        double total = 0;
        for (Employee e : staff) {
            total += e.calculatePay();
        }
        return total;
    }

    public static double calculateBonus(Employee e) {
        return e.calculatePay() * 0.10;
    }

    public static double calculateBonus(Employee e, double percent) {
        return e.calculatePay() * (percent / 100);
    }

    public static String describe(Employee e) {
        if (e instanceof HourlyEmployee he) {
            return he.getName() + " worked " + he.getHoursWorked() + " hours";
        } else if (e instanceof CommissionEmployee ce) {
            return ce.getName() + " sold GHS " + String.format("%.2f", ce.getSalesTotal());
        } else {
            return e.getName() + " is on a fixed amount";
        }
    }
}