
public class Palindrome {
    public static boolean isPalindrome(String s) {
        // your code here
        if (s == null) {
            return false;
        }
        StringBuilder temp = new StringBuilder(s.toLowerCase());
        String x = temp.reverse().toString();
        return s.toLowerCase().equals(x);
    }

    public static void main(String[] args) {
        System.out.println(Palindrome.isPalindrome("AbBa"));
        System.out.println(Palindrome.isPalindrome("Bonjour"));
    }
}
