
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
        String firstPart = "";
        String secondPart = "";
        String topPart = "";
        boolean changed = false;
        if (domainParts.length < 3 ) {
            firstPart = domainParts[0];
            secondPart = domainParts[1];
            changed = true;
        } else {
            firstPart = domainParts[0];
            secondPart = domainParts[1];
            topPart = domainParts[2];
        // System.out.println("2 element on the doimain ============+>" + domainParts[2]);
        }
        // System.out.println(Arrays.toString(domainParts[2]));
        if (changed) {
            if (!(firstPart.equals("com") || firstPart.equals("org") || firstPart.equals("net"))) {
                firstPart = "*".repeat(firstPart.length());
            }
            if (!(secondPart.equals("com") || secondPart.equals("org") || secondPart.equals("net"))) {
                secondPart = "*".repeat(secondPart.length());
            }
        } else {
            if (!(firstPart.equals("com") || firstPart.equals("org") || firstPart.equals("net"))) {
                firstPart = "*".repeat(firstPart.length());
            }
            if ((secondPart.equals("com") || secondPart.equals("org") || secondPart.equals("net"))) {
                secondPart = "*".repeat(secondPart.length());
            }

            // if (!(topPart.equals("com") || topPart.equals("org") || topPart.equals("net"))) {
            topPart = "*".repeat(topPart.length());
            // }
        }
        // for (int i = 0; i < domainParts.length - 1; i++) {
        //     // domainParts[i] = "*".repeat(domainParts[i].length());

        //     // String tld = domainParts[domainParts.length - 1].toLowerCase();
        //     || !(secondPart.equals("com") || secondPart.equals("org") || secondPart.equals("net"))
        //     || !(TopPart.equals("com") || TopPart.equals("org") || TopPart.equals("net"))) {
        //         domainParts[i] = "*".repeat(TopPart.length());
        //     }
        // }

        // domain = String.join(".", domainParts);
        // domain = firstPart + "." + secondPart + "." + topPart; 
        if (!topPart.isEmpty()) {
            domain = firstPart + "." + secondPart + "." + topPart;
        } else {
            domain = firstPart + "." + secondPart;
        }
        System.out.println("Top part ===> " + topPart);
        System.out.println("domain = " + domain);
        return username + "@" + domain;
    }
    public static void main(String[] args) throws IOException {
        System.out.println(RegexReplace.removeUnits("32cm et 50€"));
        System.out.println(RegexReplace.removeUnits("32 cm et 50 €"));
        System.out.println(RegexReplace.removeUnits("32cms et 50€!"));
        System.out.println("*****************************************************");
        System.out.println(RegexReplace.obfuscateEmail("john_doeeee@example.com"));
        System.out.println(RegexReplace.obfuscateEmail("jann@example.co.org"));
        System.out.println(RegexReplace.obfuscateEmail("jann@example.co.edu"));
        System.out.println(RegexReplace.obfuscateEmail("jackob@example.fr"));
    }
}