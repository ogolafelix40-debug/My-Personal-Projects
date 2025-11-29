import java.util.Scanner;
public class SimpleInterest {
    public static void main(String[] args) {
     Scanner scanner = new Scanner(System.in);

     System.out.println("Enter Principal Amount:Ksh");
     double principalAmount = scanner.nextDouble();
     System.out.println("Enter Loan Period:Ksh");
     int timeYears = scanner.nextInt();
     double rate = 9;

     double simpleInterest = (principalAmount * rate * timeYears)/100;
     double totalAmount = simpleInterest + principalAmount;
     
     System.out.println("The Interest is:Ksh" + simpleInterest);
     System.out.println("The Total Amount To Be Paid is:Ksh" + totalAmount);
     
     scanner.close();

    }
    
}
