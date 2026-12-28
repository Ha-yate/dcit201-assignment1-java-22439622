// Mohammed Mubarak Abdul-Nasir, 22439622, Question 3 - Polymorphism

public class HourlyEmployee extends Employee {
    private double hourlyRate;
    private double hoursWorked;

    public HourlyEmployee(String name, String staffId, double hourlyRate, double hoursWorked) {
        super(name, staffId, 0);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    @Override
    public double calculatePay() {
        if (hoursWorked <= 160) {
            return hoursWorked * hourlyRate;
        }
        double regularPay = 160 * hourlyRate;
        double overtimePay = (hoursWorked - 160) * hourlyRate * 1.5;
        return regularPay + overtimePay;
    }

    @Override
    public String getRole() {
        return "Hourly";
    }

    public double getHoursWorked() {
        return hoursWorked;
    }
}
