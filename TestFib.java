import java.util.Scanner;

public class TestFib {
    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);
        
        System.out.println("fibonacci number finder!");
        System.out.println("the fibonacci sequence: 0, 1, 1, 2, 3, 5, 8, 13, 21, 34...");
        System.out.println("-".repeat(60));
        
        System.out.print("enter which fibonacci number you want (n): ");
        int n = keyboard.nextInt();
        
        System.out.println("\ncalculating fib(" + n + ")...");
        System.out.println("-".repeat(60));
        
        // call the static fib method directly using the class name
        // we don't need to create a Fib object because fib is static
        int result = Fib.fib(n);
        
        System.out.println("-".repeat(60));
        System.out.println("fib(" + n + ") = " + result);
        
        keyboard.close();
        
        // bonus: show the whole sequence up to n
        System.out.println("\n\nthe full fibonacci sequence up to fib(" + n + "):");
        System.out.print("[");
        for (int i = 0; i <= n; i++) {
            System.out.print(Fib.fib(i));
            if (i < n) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
        // warning: calling fib repeatedly in a loop is inefficient
        // but for small n it's fine for demonstration
    }
}