import java.util.Scanner;

public class Divisors {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("This program finds all positive divisors of a number.");
        System.out.println("Enter positive integers only.");
        System.out.println("Enter 0 or negative number to quit.");
        System.out.println("--------------------------------------------");
        
        while (true) {
            System.out.print("Enter a positive integer: ");
            int n = sc.nextInt();
            
            if (n <= 0) {
                System.out.println("Program terminated.");
                break;
            }
            
            System.out.println("Divisors of " + n + " (decreasing order):");
            
            for (int i = n; i >= 1; i--) {
                if (n % i == 0) {
                    System.out.println(i);
                }
            }
            
            System.out.println("--------------------------------------------");
            
            System.out.print("Another number? (y/n): ");
            String choice = sc.next();
            
            if (choice.equalsIgnoreCase("n")) {
                System.out.println("Goodbye.");
                break;
            }
        }
        
        sc.close();
    }
}