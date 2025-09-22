public class StringReplace {
    public static String replace(String s, char target, char replacement) {
        // your code here
        if (s == null) {
            return "";
        }
        return s.replace(target, replacement);
    }
}
