
import java.util.List;

public class ListEquals {
    public static boolean areListsEqual(List<String> list1, List<String> list2) {
        if ((list1 == null && list2 != null) || (list2 == null && list1 != null)) {
            return false;
        }
        return list1.equals(list2) || (list1.isEmpty() && list2.isEmpty()) || (list1 == null && list2 == null )  ;
    }
    public static void main(String[] args) {
        System.out.println(ListEquals.areListsEqual(List.of("Alice", "Bob", "Charly", "Emily"), List.of("Alice", "Bob", "Charly", "Emily")));
        System.out.println(ListEquals.areListsEqual(List.of("Alice", "Bob", "Charly", "Emily"), List.of("Alice", "Bob", "Emily", "Charly")));
    }
}