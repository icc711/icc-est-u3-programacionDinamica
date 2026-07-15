

public class App {
    public static void main(String[] args) throws Exception {
        runFibonacci();
        //runFibonacciRecPD();
        //runFibonacci2();
        runFibonacciIter();
        Maze maze = new Maze();
    }

    private static void runFibonacci() {
        long startTime = System.nanoTime();
        int num = 48;
        long i = getFibonacci(num);
        long endTime = System.nanoTime();
        long executionTime = endTime - startTime;

        double milliseconds = (executionTime / 1_000_000.0);

        System.out.println("Fibonacci de " + num + " es " + i + "  en: " + milliseconds + " milliseconds");

    }

    private static long getFibonacci(int i) {
        if (i <= 1) {
            return i;
        }
        return getFibonacci(i - 1) + getFibonacci(i - 2);
    }

    private static void runFibonacciRecPD() {
        long startTime = System.nanoTime();
        int num = 48;
        long[] cache = new long[num + 1];
        long i = getFibonacciPD(num, cache);
        long endTime = System.nanoTime();
        long executionTime = endTime - startTime;

        double milliseconds = (executionTime / 1_000_000.0);

        System.out.println("Fibonacci RPD de " + num + " es " + i + "  en: " + milliseconds + " milliseconds");
    }

    /*private static long getFibonacciPD(int num, long [] memo) {
        long[] fib = new long[num + 1];
        fib[0] = 0;
        fib[1] = 1;

        for (int i = 2; i <= num; i++) {
            fib[i] = fib[i - 1] + fib[i - 2];
        }

        return fib[num];
    }*/

    private static long getFibonacciPD(int n, long[]memo){
        if (n<= 1){
            return n;
        } if (memo[n] != 0){
            return memo[n];
        }
        memo [n] = getFibonacciPD(n-1, memo)
                 + getFibonacciPD(n-2, memo);
        return memo[n];
    }

    private static void runFibonacciT() {
        long startTime = System.nanoTime();
        int num = 48;
        long i = getFibonacciT(num);
        long endTime = System.nanoTime();
        long executionTime = endTime - startTime;

        double milliseconds = (executionTime / 1_000_000.0);

        System.out.println("Fibonacci de " + num + " es " + i + "  en: " + milliseconds + " milliseconds");

    }
    private static long getFibonacciT(int i) {
        if (i <= 1) {
            return i;
        }
        return getFibonacciT(i - 1) + getFibonacciT(i - 2);
    }

    private static void runFibonacciIter() {
        long startTime = System.nanoTime();
        int num = 48;
        long i = getFibonacciIter(num);
        long endTime = System.nanoTime();
        long executionTime = endTime - startTime;

        double milliseconds = (executionTime / 1_000_000.0);

        System.out.println("Fibonacci Iterativo de " + num + " es " + i + "  en: " + milliseconds + " milliseconds");
    }

    private static long getFibonacciIter(int num){
        if (num <= 1) 
            return num;
        long a = 0, b = 1;
        long res  = 0;
        for (int i = 2; i <= num; i++) {
            res = a + b;
            a = b;
            b = res;
        }
        return res;
    }
}
