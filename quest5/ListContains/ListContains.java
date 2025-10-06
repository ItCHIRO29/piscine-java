
import java.util.List;

public class ListContains {


    public static boolean containsValue(List<Integer> list, Integer value) {
        // Method[] temp = List.class.getMethods();
        // for (Method m : temp) {
        //     System.out.println(m.getName());
        // }
        return list.contains(value);
    }
    public static void main(String[] args) {
        System.out.println(ListContains.containsValue(List.of(9, 13, 8, 23, 1, 0, 89), 8));
        System.out.println(ListContains.containsValue(List.of(9, 13, 8, 23, 1, 0, 89), 10));
    }
}