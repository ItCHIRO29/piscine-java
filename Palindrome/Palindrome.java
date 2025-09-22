package Palindrome;

public class Palindrome {
    public static boolean isPalindrome(String s) {
        // your code here
        if (s == null) {
            return false;
        }
        StringBuilder temp = new StringBuilder(s);
        String x = temp.reverse().toString();
        return s.equals(x);
    }

    public static void main(String[] args) {
        System.out.println(Palindrome.isPalindrome("bob"));
        System.out.println(Palindrome.isPalindrome("Bonjour"));
    }
}
