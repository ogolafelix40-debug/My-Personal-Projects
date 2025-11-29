import java.util.Scanner;
public class ReverseVAT{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Enter total Price:Ksh");
        double totalPrice = input.nextDouble();
        double vatRate = 16;

        double vat = (totalPrice * vatRate)/(100 + vatRate);

        System.out.println("Reverse Value Added Tax is:ksh" + vat);
        input.close();
    }
}