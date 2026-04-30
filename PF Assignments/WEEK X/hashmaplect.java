import java.util.ArrayList;
import java.util.HashMap;

public class hashmaplect {
    public static void main(String[] args) {
        HashMap<String, ArrayList<String>> students = new HashMap<>();
        ArrayList<String> names = new ArrayList<>();
        names.add("chomu");
        names.add("nigga");
        names.add("bakchod");
        names.add("mommy daddy");
        students.put("Shameer", names);
        // students.put("Ebad");
        for (String name : students.keySet()) {
            System.out.println(name + ": " + students.get(name));
        }
    }
}
