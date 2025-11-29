import java.util.Scanner;
public class CompoundInterest {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        // Step 1 Input Principal,Rate and Time
        System.out.println("Enter Principal amount(P):Ksh");
        double p = input.nextDouble();
        System.out.println("Enter Rate(r% per year):");
        double r = input.nextDouble();
        System.out.println("Enter Time(t in Years):");
        double t = input.nextDouble();
        
        //Step 2 Convert rate to Decimal
        double rateDecimal = r/100;

        //Step 3 Apply Compound Interest Formula
        double A = p*Math.pow((1+rateDecimal) , t);

        //Step 4 Calculate Compound Interest
        double CI = A - p;

        //Step 5 Display Results
        System.out.println("-------------------------------------------");
        System.out.println("The Total Amount :Ksh" + A);
        System.out.println("Compound Interest is:Ksh" + CI);
        System.out.println("-------------------------------------------");

    }
    
}
