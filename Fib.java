public class Fib {
    
    // recursive method to calculate fibonacci numbers
    // static because we want to call it directly without creating a Fib object
    // think: we don't need to store any data about a specific Fib instance
    // it's just a utility method that takes a number and returns a number
    public static int fib(int n) {
        // print statement to trace the recursive calls
        // this helps us understand the order of recursive calls
        System.out.println("now control is in fib(" + n + ")");
        
        // base case #1: fib(0) = 0
        if (n == 0) {
            System.out.println("  base case reached! fib(0) returns 0");
            return 0;
        }
        
        // base case #2: fib(1) = 1
        if (n == 1) {
            System.out.println("  base case reached! fib(1) returns 1");
            return 1;
        }
        
        // recursive case: fib(n) = fib(n-1) + fib(n-2)
        // this is where the function calls itself (twice!)
        int result = fib(n - 1) + fib(n - 2);
        System.out.println("  fib(" + n + ") = fib(" + (n-1) + ") + fib(" + (n-2) + ") = " + result);
        return result;
    }
}