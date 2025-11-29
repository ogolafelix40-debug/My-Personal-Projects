import java.util.Scanner;
public class SimpleCalculator {
    public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
     //Ask for the first number
    System.out.println("Enter the first number:");
    double num1 = scanner.nextDouble();
     // Ask for the operator
     System.out.println("Enter an operater (+, -, *, /):");
    char operator =scanner.next().charAt(0);
    // Ask for the second number
    System.out.println("Enter the second number:");
    double num2 = scanner.nextDouble();
    double result;
    
    // perform calculatin based on the operator
    switch (operator) {
        case '+':
            result = num1 + num2;
            break;
            case '-':
            result = num1 - num2;
            break;
            case '*':
            result = num1 * num2;
            break;
            case '/':
            if ( num2 ! = 0) {
               result = num1 / num2;
        }else if{
    System.out.println("Error: Division by zero is not allowed.");
    scanner.close();
}
            break;
            default:
            System.out.println("Invalid operator! Please use +, -, *, or /.");
            scanner.close();
    }}

   
    }

