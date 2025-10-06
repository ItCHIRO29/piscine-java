import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class Wedding {
    public static Map<String, String> createCouple(Set<String> first, Set<String> second) {
        List<String> l1 = new ArrayList<>(first);
        List<String> l2 = new ArrayList<>(second);

        Collections.shuffle(l1);
        Collections.shuffle(l2);

        Map<String,String> res = new HashMap<>();

        int size = Math.min(l1.size(), l2.size());

        for (int i = 0; i < size; i++) {
            res.put(l1.get(i),l2.get(i));
        }
        return res;
    }
    public static void main(String[] args) {
        System.out.println(Wedding.createCouple(Set.of("Pikachu", "Dracaufeu", "Tortank"), Set.of("Legolas", "Aragorn", "Gimli")));
    }
}