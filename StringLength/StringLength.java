public class StringLength {
    public static int getStringLength(String s) {
        if (s != "" || s != null) {
            return s.length();
        } else {
            return 0;
        }
    }

    // public static void main(String[] args) {
    // System.out.println(getStringLength("hello"));
    // }
}
