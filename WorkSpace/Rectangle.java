import java.util.Scanner;
public class Rectangle {
    public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);

    System.out.println("Enter length of a rectangle");
    double length = scanner.nextDouble();

    System.out.println("Enter width of a rectangle");
    double width = scanner.nextDouble();

    double area = length * width;
    System.out.println("The Area of a rectangle is: " + area);

    double perimeter = 2 * (length + width);
    System.out.println("The Perimeter of a Rectangle is:" + perimeter);

    scanner.close();



    }
}