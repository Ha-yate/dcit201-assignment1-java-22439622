// Mohammed Mubarak Abdul-Nasir, 22439622, Question 3 - Polymorphism

public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = new Employee[4];

        staff[0] = new Employee("Ama Mensah", "EMP001", 3500.00);
        staff[1] = new HourlyEmployee("Kojo Asante", "EMP002", 15.00, 172);
        staff[2] = new CommissionEmployee("Efua Owusu", "EMP003", 1000.00, 8000.00, 0.05);
        staff[3] = new Intern("Yaw Boateng", "EMP004");

        for (Employee e : staff) {
            System.out.println(e);
        }

        System.out.println();
        System.out.printf("Total payroll: GHS %.2f%n", Payroll.totalPayroll(staff));

        Employee sample = staff[1];
        System.out.printf("Standard bonus (10%%) for %s: GHS %.2f%n",
                sample.getName(), Payroll.calculateBonus(sample));
        System.out.printf("Custom bonus (15%%) for %s: GHS %.2f%n",
                sample.getName(), Payroll.calculateBonus(sample, 15));

        System.out.println();
        for (Employee e : staff) {
            System.out.println(Payroll.describe(e));
        }
    }
}
