public class StringLength {
    public static int getStringLength(String s) {
        if (s == null) {
            return 0;
        }
        return s.length();
    }

    public static void main(String[] args) {
        System.out.println(getStringLength(null));
    }
}
