import java.util.Scanner;

public class Recursion {
    public static void printName(String name, int cnt, int n) {
        if (cnt == n) {
            return;
        }
        System.out.println(name);
        printName(name, cnt + 1, n);
//        for (int i = 1; i <= n; i++) {
//            System.out.println(name);
//        }
    }

    public static void print1ToN(int i, int n) {
        if (i > n) {          // Recursive Method
            return;
        }
        System.out.print(i + " ");
        print1ToN(i + 1, n);

//        for (int j = 1; j <= n; j++) {      // Iterative Method
//            System.out.print(j + " ");
//        }
    }
    public static void printNto1(int n) {
        if (n == 0) {             // Recursive
            return;
        }
        System.out.print(n + " ");
        printNto1(n - 1);
//        for (int i = n; i > 0; i--) {       // Iterative
//            System.out.print(i + " ");
//        }
    }
    public static int printSumFrom1ToN(int n) {
        if (n == 1) {
            return 1;
        }
        return n + printSumFrom1ToN(n - 1);
    }
    public static int factorialOfANumber(int n) {
        if (n == 1) {
            return 1;
        }
        return n * factorialOfANumber(n - 1);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Please Enter the name : ");
        String name = sc.nextLine();
        System.out.print("Please Enter the number of times it must repeat : ");
        int n = sc.nextInt();
        System.out.println("Output for recursive Name Printing : ");
        printName(name, 0, n);

        System.out.println("Output for 1 to N : ");
        print1ToN(1, n);
        System.out.println();

        System.out.println("Output for N to 1 : ");
        printNto1(n);
        System.out.println();

        System.out.println("Sum from 1 to N : ");
        System.out.println(printSumFrom1ToN(n));
        System.out.println();

        System.out.println("Factorial of given number " + n + " is : ");
        System.out.println(factorialOfANumber(n));
    }
}
