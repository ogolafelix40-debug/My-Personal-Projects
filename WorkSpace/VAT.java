import java.util.Scanner;
public class VAT{
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Enter TV Price Before VAT:Ksh");
        double priceBeforevat = scanner.nextDouble();
        System.out.println("Enter your selling price:Ksh");
        double sellingPrice = scanner.nextDouble();
        double vatRate = 0.18;

        double vat = priceBeforevat * vatRate;
        double priceAftervat = priceBeforevat + vat;
        double profit = sellingPrice - priceAftervat;

        System.out.println("-----------------");
        System.out.println("Value Added Tax is:Ksh" + vat);
        System.out.println("Amount after VAT is:Ksh" + priceAftervat);
        System.out.println("Profit is:Ksh" + profit);
        System.out.println("------------------");
        scanner.close();


    }
}