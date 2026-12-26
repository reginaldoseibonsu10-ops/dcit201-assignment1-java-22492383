// Name: REGINALD FIIFI OSEI-BONSU
// Student ID: 22492383
// Question 3

public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
                new Employee("Akua Owusu", "S001", 4000),
                new HourlyEmployee("Kwame Asante", "H002", 20, 170),
                new CommissionEmployee("Esi Quaye", "C003", 2000, 30000, 0.05),
                new Intern("Yaw Darko", "I004")
        };

        for (Employee e : staff) {
            System.out.println(e);
        }

        System.out.printf("Total payroll: GHS %.2f%n", Payroll.totalPayroll(staff));
        System.out.printf("Default bonus (10%%) for %s: GHS %.2f%n",
                staff[0].getName(), Payroll.calculateBonus(staff[0]));
        System.out.printf("Bonus at 15%% for %s (%s): GHS %.2f%n",
                staff[0].getName(), staff[0].getStaffId(), Payroll.calculateBonus(staff[0], 15));

        for (Employee e : staff) {
            System.out.println(Payroll.describe(e));
        }

        // exactly 160 hours: no overtime
        System.out.println(new HourlyEmployee("Abena Ofori", "H005", 20, 160));
    }
}
