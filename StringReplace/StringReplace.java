public class StringReplace {
    public static String replace(String s, String target, String replacement) {
        // your code here
        if (s == null || target == null || replacement == null) {
            return "";
        }
        return s.replace(target, replacement);
    }
}
