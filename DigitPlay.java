import java.util.Scanner;

public class DigitPlay {
    
    // recursive method to count how many digits in a number
    // example: numDigits(3278) = 4
    // example: numDigits(32780) = 5
    public static int numDigits(int n) {
        // base case: if n is a single digit (between -9 and 9)
        // math.abs handles negative numbers by making them positive
        if (Math.abs(n) < 10) {
            return 1;
        }
        
        // recursive case: remove the last digit and count the rest
        // integer division by 10 chops off the last digit
        // example: 3278 / 10 = 327
        return 1 + numDigits(n / 10);
    }
    
    // recursive method to sum all digits in a number
    // example: sumDigits(321) = 3 + 2 + 1 = 6
    // example: sumDigits(1234) = 1 + 2 + 3 + 4 = 10
    public static int sumDigits(int n) {
        // make negative numbers positive for summing
        // the sum of digits should be the same regardless of sign
        // example: sumDigits(-321) should still be 6
        int absN = Math.abs(n);
        
        // base case: if n is a single digit, return that digit
        if (absN < 10) {
            return absN;
        }
        
        // recursive case: 
        // last digit = absN % 10 (remainder when divided by 10)
        // remaining digits = absN / 10 (integer division)
        // sum = last digit + sum of remaining digits
        int lastDigit = absN % 10;
        int remainingDigits = absN / 10;
        
        return lastDigit + sumDigits(remainingDigits);
    }
    
    // bonus: recursive method to count digits without using abs
    // this one just assumes positive numbers
    public static int countDigitsPositive(int n) {
        if (n < 10) {
            return 1;
        }
        return 1 + countDigitsPositive(n / 10);
    }
    
    // bonus: recursive method to find the sum of digits with tracing
    public static int sumDigitsWithTrace(int n) {
        int absN = Math.abs(n);
        System.out.println("  sumDigits(" + n + ") called");
        
        if (absN < 10) {
            System.out.println("    base case: returning " + absN);
            return absN;
        }
        
        int lastDigit = absN % 10;
        int remaining = absN / 10;
        int result = lastDigit + sumDigitsWithTrace(remaining);
        
        System.out.println("    sumDigits(" + n + ") = " + lastDigit + " + sumDigits(" + remaining + ") = " + result);
        return result;
    }
    
    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);
        
        System.out.println("digit counter and summer!");
        System.out.println("=".repeat(60));
        
        // ---------- test numDigits ----------
        System.out.println("\npart 1: counting digits");
        System.out.println("-".repeat(40));
        
        int[] testNumbers = {3278, 32780, 5, 100, 12345, -3278, -5, 0};
        
        for (int num : testNumbers) {
            int digitCount = numDigits(num);
            System.out.println("numDigits(" + num + ") = " + digitCount);
        }
        
        // ---------- test sumDigits ----------
        System.out.println("\n\npart 2: summing digits");
        System.out.println("-".repeat(40));
        
        int[] sumTests = {321, 1234, 5, 100, 999, -321, -555, 0};
        
        for (int num : sumTests) {
            int digitSum = sumDigits(num);
            System.out.println("sumDigits(" + num + ") = " + digitSum);
        }
        
        // ---------- interactive testing ----------
        System.out.println("\n\nwant to try your own numbers?");
        System.out.print("enter a number (or 0 to quit): ");
        int userNum = keyboard.nextInt();
        
        while (userNum != 0) {
            System.out.println("\ncalculating for " + userNum + ":");
            System.out.println("  number of digits: " + numDigits(userNum));
            System.out.println("  sum of digits: " + sumDigits(userNum));
            
            // optional: show the recursive trace
            System.out.println("\n  recursive trace for sumDigits:");
            sumDigitsWithTrace(userNum);
            
            System.out.print("\nenter another number (or 0 to quit): ");
            userNum = keyboard.nextInt();
        }
        
        System.out.println("\ngoodbye!");
        keyboard.close();
        
        // ---------- explanation ----------
        System.out.println("\n\n" + "=".repeat(60));
        System.out.println("how recursion works for sumDigits(321):");
        System.out.println("-".repeat(40));
        System.out.println("sumDigits(321) = 1 + sumDigits(32)");
        System.out.println("sumDigits(32)  = 2 + sumDigits(3)");
        System.out.println("sumDigits(3)    = 3 (base case)");
        System.out.println("going back up: 3 -> 2+3=5 -> 1+5=6");
        System.out.println("final answer: 6");
        
        System.out.println("\n\nwhy static methods?");
        System.out.println("static methods belong to the CLASS, not any specific OBJECT");
        System.out.println("we can call Fib.fib(5) directly without doing new Fib().fib(5)");
        System.out.println("makes sense for utility methods that don't need object data");
    }
}