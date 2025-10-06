
import java.io.IOException;

public class RegexReplace {
    public static String removeUnits(String s) {
        if (s == null || s.isEmpty()) {
            return null;
        }
    // Remove "cm" if directly after a number and followed by space, punctuation, or end of string
        s = s.replaceAll("(\\d+)cm(?=\\s|[.!?,]|$)", "$1");

        // Remove "€" if directly after a number and followed by space, punctuation, or end of string
        s = s.replaceAll("(\\d+)€(?=\\s|[.!?,]|$)", "$1");
    
    return s;
}
    
    public static String obfuscateEmail(String s) {
        if (s == null || s.isEmpty()) {
            return null;
        }
        String[] parts = s.split("@");
        if (parts.length != 2) return s;  // Invalid email, return as-is

        String username = parts[0];
        String domain = parts[1];

        // Obfuscate username
        if (username.matches(".*[._-].*")) {
            char[] chars = username.toCharArray();
            String stars = "";
            String user = "";
            for (int i = 0; i < chars.length; i++) {
                user += chars[i];
                if (chars[i] == '.' || chars[i] == '_' || chars[i] == '-') {
                    // if (i - 1 >= 0) chars[i - 1] = '*';
                    // if (i + 1 < chars.length) chars[i + 1] = '*';
                    stars = "*".repeat(username.length() - (i + 1));
                    break;
                }
            }
            // username = new String(chars);
            username = user + stars;
        } else {
            int len = username.length();
            int toHide = Math.min(3, len);
            username = username.substring(0, toHide) + "*".repeat(len-toHide);
        }

        // Obfuscate domain
        String[] domainParts = domain.split("\\.");
        for (int i = 0; i < domainParts.length - 1; i++) {
            domainParts[i] = "*".repeat(domainParts[i].length());
        }

        String tld = domainParts[domainParts.length - 1].toLowerCase();
        if (!(tld.equals("com") || tld.equals("org") || tld.equals("net"))) {
            domainParts[domainParts.length - 1] = "*".repeat(tld.length());
        }

        domain = String.join(".", domainParts);

        return username + "@" + domain;
    }
    public static void main(String[] args) throws IOException {
        System.out.println(RegexReplace.removeUnits("32cm et 50€"));
        System.out.println(RegexReplace.removeUnits("32 cm et 50 €"));
        System.out.println(RegexReplace.removeUnits("32cms et 50€!"));
        System.out.println("*****************************************************");
        System.out.println(RegexReplace.obfuscateEmail("john_doeeee@example.com"));
        System.out.println(RegexReplace.obfuscateEmail("jann@example.co.org"));
        System.out.println(RegexReplace.obfuscateEmail("jackob@example.fr"));
    }
}