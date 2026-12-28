// Mohammed Mubarak Abdul-Nasir, 22439622, Question 3 - Polymorphism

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
        if (e instanceof HourlyEmployee hourly) {
            return e.getName() + " worked " + hourly.getHoursWorked() + " hours.";
        } else if (e instanceof CommissionEmployee commission) {
            return e.getName() + " sold GHS "
                    + String.format("%.2f", commission.getSalesTotal()) + " worth of goods.";
        } else {
            return e.getName() + " is on a fixed amount.";
        }
    }
}
