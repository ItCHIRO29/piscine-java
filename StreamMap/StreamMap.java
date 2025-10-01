
import java.io.IOException;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StreamMap {
    public static Integer sumOfStringLength(Stream<String> s) {
        int tot = s.mapToInt(String::length).sum();
        return tot;
    }

    public static List<String> upperCaseAllString(Stream<String> s) {
        List<String> upper = s.map(str -> str.toUpperCase()).toList();
        return upper;
    }
    
    public static Set<Integer> uniqIntValuesGreaterThan42(Stream<Double> s) {
        // Set res = new HashSet<>();
        Set res = s.filter(d -> d > 24).map(Double::intValue).collect(Collectors.toSet()); 
        return res;
    }
    public static void main(String[] args) throws IOException {
        System.out.println(StreamMap.sumOfStringLength(Stream.of("Bonjour", "le", "monde !")));
        System.out.println(StreamMap.upperCaseAllString(Stream.of("IL", "Fait", "beaU !!")));
        System.out.println(StreamMap.uniqIntValuesGreaterThan42(Stream.of(23.439, 42.34, 39194.4)));
    }
}