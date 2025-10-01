import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class ListSearchIndex {
    public static Integer findLastIndex(List<Integer> list, Integer value) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        return list.lastIndexOf(value) == -1 ? null : list.lastIndexOf(value);
    }
    public static Integer findFirstIndex(List<Integer> list, Integer value) {
        // List<Integer> temp = new ArrayList<>(list);
        // Collections.reverse(temp);
        if (list == null || list.isEmpty()) {
            return null;
        }
        return list.indexOf(value) == -1 ? null : list.indexOf(value);
    }
    public static List<Integer> findAllIndexes(List<Integer> list, Integer value) {
                if (list == null || list.isEmpty()) {

            return List.of();
        }
         List<Integer> res = new ArrayList<>();

        for (int i = 0; i < list.size(); i++) {
            if (Objects.equals(list.get(i), value)) {
                res.add(i);
            } else {
                return res;
            }
        }
        return res;
    }
    public static void main(String[] args) {
        System.out.println(ListSearchIndex.findLastIndex(List.of(9, 13, 89, 8, 23, 1, 0, 89), 89));
        System.out.println(ListSearchIndex.findFirstIndex(List.of(9, 13, 89, 8, 23, 1, 0, 89), 89));
        System.out.println(ListSearchIndex.findAllIndexes(List.of(9, 13, 89, 8, 23, 1, 0, 89), 88).toString());
    }
}