import java.util.Scanner;
public class HirePurchase {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the number of months: ");
        int months = scanner.nextInt();

        System.out.println("Enter deposit amount: ");
        int deposit = scanner.nextInt();

        System.out.println("Enter the total amount to be paid: ");
        int totalAmount = scanner.nextInt();

        int monthlyInstallment = (totalAmount - deposit)/months;
        System.out.println("The monthly isntallment is: " + monthlyInstallment);

        int hirePurchase = deposit + (monthlyInstallment * months);
        System.out.println("The Hire Purchase is: " + hirePurchase);

        scanner.close();



    }

}