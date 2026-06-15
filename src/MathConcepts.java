import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class MathConcepts {
    public static int countDigits(int n) {
        int ans = 0;
        while (n != 0) {
            ans++;
            n /= 10;
        }
        return ans;
    }
    public static int reverseANumber(int n) {
        int revnum = 0;
        while (n != 0) {
            int digit = n % 10;
            revnum = (revnum * 10) + digit;
            n = n / 10;
        }
        return revnum;
    }
    public static boolean palindromeNumber(int n) {
        int revnum = 0;
        int temp = n;
        while (n != 0) {
            int digit = n % 10;
            revnum = (revnum * 10) + digit;
            n = n / 10;
        }
        if (temp == revnum) {
            return true;
        }
        return false;
    }
    public static boolean armstrongNumber(int n) {
        int t = n;
        int sum = 0;
        int ans = 0;
        int r = n;
        while (r != 0) {
            ans++;
            r /= 10;
        }
        while (n != 0) {
            int d = n % 10;
            int mul = 1;
            for (int i = 0; i < ans; i++) {
                mul *= d;
            }
            sum += mul;
            n /= 10;
        }
        if (t == sum) {
            return true;
        }
        return false;
    }
    public static void findAllDivisors(int n) {
        System.out.print("Divisors of N are : ");
        /*for (int i = 1; i <= n; i++) {
            if (n % i == 0) {
                System.out.print(i + " ");
            }
        }*/
        List<Integer> list = new ArrayList<>();
        for (int i = 1; i * i <= n; i++) {
            if (n % i == 0) {
                list.add(i);
                if (i != n / i) {
                    list.add(n / i);
                }
            }
        }
        Collections.sort(list);
        for (int i = 0; i < list.size(); i++) {
            System.out.print(list.get(i) + " ");
        }
        System.out.println();
    }
    public static boolean checkIfPrime(int n) {
        List<Integer> list = new ArrayList<>();
        for (int i = 1; i * i <= n; i++) {
            if (n % i == 0) {
                list.add(i);
                if (i != n / i) {
                    list.add(n / i);
                }
            }
        }
        if (list.size() == 2) {
            return true;
        }
        return false;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number : ");
        int n = sc.nextInt();

        System.out.println("Digit Count = " + countDigits(n));
        System.out.println("Reversed number = " + reverseANumber(n));
        System.out.println("Is it a Palindrome = " + palindromeNumber(n));
        System.out.println("Is it a ArmStrong = " + armstrongNumber(n));
        findAllDivisors(n);
        System.out.println("The given number is prime : " + checkIfPrime(n));

    }
}
