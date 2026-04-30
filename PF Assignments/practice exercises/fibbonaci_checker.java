import java.util.ArrayList;
import java.util.Scanner;

public class fibbonaci_checker {
    public static void main(String[] args) {
        Scanner ki = new Scanner(System.in);
        System.out.println("Enter a number you wanna check: ");
        int num = ki.nextInt();
        fibbonaci(num);
        ki.close();

    }

    static void fibbonaci(int num) {
        ArrayList<Integer> fibbonaci = new ArrayList<>();
        fibbonaci.add(0);
        fibbonaci.add(1);
        if (num == 0 || num == 1) {
            System.out.println("yes the number Exist in fibbonacci series");
            return;
        }
        for (int i = 1; num > fibbonaci.get(i); i++) {
            fibbonaci.add(fibbonaci.get(i - 1) + fibbonaci.get(i));
            if (num == fibbonaci.get(fibbonaci.size() - 1)) {
                System.out.println("yes the number Exist in fibbonacci series");
                return;
            }

        }

        System.out.println("No, the number does not exist in Fibonacci series");
    }
}