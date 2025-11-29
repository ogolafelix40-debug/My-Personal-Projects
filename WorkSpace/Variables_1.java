import java.util.Scanner;
public class Variables_1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter your name");
        String name = scanner.nextLine();

        System.out.println("Enter your age");
        int age = scanner.nextInt();

        System.out.println("Enter your ID");
        int ID = scanner.nextInt();

        System.out.println("Enter the grade you scored in the National exams");
        char grade = scanner.next().charAt(0);

        System.out.println("Enter your gender ( true for male, false for female):");
        boolean isMale = scanner.nextBoolean();
        /*  boolean isMale = false;
          if (isMale) {
           System.out.println("Gender: Male");
         } else {System.out.println("Gender: Female");
         }*/
        System.out.println("===============================");
        System.out.println("Your name is " + name);
        System.out.println("You are " + age + " years old");
        System.out.println("Your ID is " + ID);
        System.out.println("You scored a grade of " + grade + " plain in the national exams");
        System.out.println("You are a  " + (isMale ? "Male" : "Female"));
        System.out.println("=============================");


    }
    
}
