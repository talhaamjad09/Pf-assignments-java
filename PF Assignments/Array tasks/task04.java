import java.util.ArrayList;

public class task04 {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);
        list.add(6);
        list.add(7);
        System.out.println("Before");
        System.out.println(list);
        for (int i = 0; i < list.size() / 2; i++) {
            int j = list.size() - 1 - i;
            int num = list.get(i);
            list.set(i, list.get(j));
            list.set(j, num);
        }
        System.out.println("After");
        System.out.println(list);
    }
}
