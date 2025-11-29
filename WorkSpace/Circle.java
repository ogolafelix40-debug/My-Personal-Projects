import java.util.Scanner;
public class Circle {
    public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    double PI =  3.142; //Or  Math.PI
    System.out.println("Enter radius of a circle:");
    double radius = scanner.nextDouble();
     
    double area = PI*radius*radius;
    System.out.println("The Area of a circle is: " + area);

    double circumference = 2*PI*radius;
    System.out.println("The Circumfernce of a circle is: " + circumference);

    scanner.close();
    
    }
}