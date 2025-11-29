import java.util.Scanner;
public class AdultOrMinor {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter your name");
        String name = scanner.next();

        System.out.println("Enter your age");
        int age = scanner.nextInt();

        if(age >= 18){
            System.out.println(name + ", you are an adult, you can make your own decisions");
        }
        else {
            System.out.println(name +", you are a minor, seek guidance from your parents!");
        }
        scanner.close();
    }
}