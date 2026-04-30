import java.util.ArrayList;

public class task02 {
    public static void main(String[] args) {
        ArrayList<Integer> IntList = new ArrayList<>();
        ArrayList<Integer> DupList = new ArrayList<>();
        IntList.add(1);
        IntList.add(2);
        IntList.add(3);
        IntList.add(2);
        IntList.add(4);
        IntList.add(5);
        IntList.add(3);
        IntList.add(6);
        IntList.add(1);
        System.out.println(IntList);
        for (int j = 0; j < IntList.size(); j++) {

            for (int i = j; i < IntList.size() - 1; i++) {
                if (IntList.get(j).equals(IntList.get(i + 1))) {
                    if (!DupList.contains(IntList.get(j))) {

                        DupList.add(IntList.get(j));
                    }
                    break;
                }
            }
        }
        System.out.println(DupList);
    }
}
