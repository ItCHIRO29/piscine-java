import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;

public class KeepTheChange {
    public static List<Integer> computeChange(int amount, Set<Integer> coins) {
        List<Integer> coinsList = new ArrayList<>(coins);
        
        coinsList.sort(Collections.reverseOrder());
        
        List<Integer> res = new ArrayList<>();

        for (Integer coin : coinsList) {
            while (amount >= coin) {
                amount -= coin;
                res.add(coin);
            }
        }
        
        if (amount != 0) {
            return List.of();
        }
        return res;
    }

    public static void main(String[] args) {
        System.out.println(KeepTheChange.computeChange(18, Set.of(1, 3, 7)));
    }
}