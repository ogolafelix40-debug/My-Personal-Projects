import java.util.Scanner;
public class Discount {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double discount;
        //prompt user to enter amount
        System.out.println("Enter the amount:");
        double amount = scanner.nextDouble();
      
        if(amount>500){
            discount = amount * 0.1;
         }
         else if(amount>=1000 && amount<=5000){
            discount = amount * 0.5;
         }
         else{
            discount = 0;
         }
         double amountToPay = amount - discount;
         System.out.println("Initial amount;" + amount);
         System.out.println("Discount" + discount);
         System.out.println("Amount to pay:" + amountToPay);
         
         scanner.close();
    }
} 
    

