import java.util.Scanner;

public class lcm_gcd_calc {
    public static void main(String[] args) {
        Scanner ki = new Scanner(System.in);
        System.out.print("Enter the first number: ");
        int num1 = ki.nextInt();
        System.out.print("Enter the second number: ");
        int num2 = ki.nextInt();
        System.out.println("LCM = " + lcm(num1, num2));
        System.out.println("GCD = " + gcd(num1, num2));
        ki.close();
    }

    static int gcd(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    static int lcm(int a, int b) {
        return (a * b) / gcd(a, b);
    }

}
