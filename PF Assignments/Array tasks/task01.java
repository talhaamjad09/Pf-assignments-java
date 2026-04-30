import java.util.ArrayList;

public class task01 {
    public static void main(String[] args) {
        ArrayList<Integer> IntList = new ArrayList<>();

        ArrayList<Integer> positiveInt = new ArrayList<>();
        IntList.add(5);
        IntList.add(-3);
        IntList.add(8);
        IntList.add(-1);
        IntList.add(12);
        IntList.add(-7);
        IntList.add(4);

        System.out.println("unsorted list:");
        System.out.println(IntList);
        for (int num : IntList) {
            if (num > 0) {
                positiveInt.add(num);
            }
        }

        System.out.println("sorted list:");
        System.out.println(positiveInt);

    }
}