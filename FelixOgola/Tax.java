import java.util.Scanner;

public class Tax {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Input salary
        System.out.print("Enter monthly salary (Ksh): ");
        double salary = scanner.nextDouble();

        double personalRelief = 2400.0;
        double tax = 0.0;

        // Band 1: first 24,000 @ 10%
        double band1 = Math.min(salary, 24000);
        tax += band1 * 0.10;

        // Band 2: next 16,000 (24,001 to 40,000) @ 15%
        if (salary > 24000) {
            double band2 = Math.min(salary - 24000, 16000);
            tax += band2 * 0.15;
        }

        // Band 3: above 40,000 @ 25%
        if (salary > 40000) {
            double band3 = salary - 40000;
            tax += band3 * 0.25;
        }

        // Apply personal relief
        double taxPayable = tax - personalRelief;
        if (taxPayable < 0) {
            taxPayable = 0; // Tax cannot be negative
        }

        double netSalary = salary - taxPayable;

        // Output results
        System.out.println("-------------------------");
        System.out.println("Gross Salary: Ksh " + salary);
        System.out.println("Tax Before Relief: Ksh " + tax);
        System.out.println("Tax After Relief: Ksh " + taxPayable);
        System.out.println("Net Salary: Ksh " + netSalary);
        System.out.println("-------------------------");

        scanner.close();
    }
}
