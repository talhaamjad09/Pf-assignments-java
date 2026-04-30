import java.util.ArrayList;
import java.util.Scanner;

public class fibbonaci_gen {
    public static void main(String[] args) {
        Scanner ki = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = ki.nextInt();
        fibbonaci(n);
        ki.close();
    }

    static void fibbonaci(int num) {
        ArrayList<Integer> fibbonaci = new ArrayList<>();
        fibbonaci.add(0);
        fibbonaci.add(1);
        for (int i = 1; num > fibbonaci.get(i); i++) {
            fibbonaci.add(fibbonaci.get(i - 1) + fibbonaci.get(i));
        }
        System.out.println(fibbonaci);
    }
}
