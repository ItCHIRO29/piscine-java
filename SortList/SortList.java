import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class SortList {

    public static List<Integer> sort(List<Integer> list) {
        if (list == null ) {
            return List.of();
        } else if (list.isEmpty()) {
            return null;
        }
        List<Integer> res = new ArrayList<>(list);
        Collections.sort(res);
        return res;
    }

    public static List<Integer> sortReverse(List<Integer> list) {
        if (list == null ) {
            return List.of();
        } else if (list.isEmpty()) {
            return null;
        }
        List<Integer> res = new ArrayList<>(list);
        Collections.sort(res);
        Collections.reverse(res);
        return res;
    }
     public static void main(String[] args) {
        System.out.println(SortList.sort(List.of(15, 1, 14, 18, 14, 98, 54, -1, 12)).toString());
        System.out.println(SortList.sortReverse(List.of(15, 1, 14, 18, 14, 98, 54, -1, 12)).toString());
    }
}