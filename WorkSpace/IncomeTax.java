import java.util.Scanner;
public class IncomeTax{
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter your monthly salasy: Ksh");
        double monthlySalary = scanner.nextDouble();
        double personalRelief = 24000.0;
        double tax = 0.0;

        //Band 1 : first 24000 @ 10%
        double band1 = Math.min(monthlySalary, 24000);
        tax += band1 * 0.10; 

        //Band 2 : next 16000(24000 to 40000) @ 15%
        if (monthlySalary > 24000){
            double band2 = Math.min(monthlySalary-24000, 16000);
            tax+= band2 * 0.15;
        } 
        //Band 3 : above 40000 @ 25%
        if (monthlySalary >40000){
            double band3 = monthlySalary - 40000;
            tax += band3* 0.25;
        }
        //Apply personal relief
        double taxPayable = tax - personalRelief;
        if(taxPayable<0){
            taxPayable = 0; //Tax cannot be negative
        }

        double netSalary = monthlySalary - taxPayable;
        //Output results
        System.out.println("-----------------------");
        System.out.println("Gross salary:Ksh" + monthlySalary);
        System.out.println("Tax Before Relief:Ksh" + tax);
        System.out.println("Tax After Relief:Ksh" + taxPayable);
        System.out.println("Net Salary:Ksh" + netSalary);
        System.out.println("-----------------------");

        scanner.close();
    }
}