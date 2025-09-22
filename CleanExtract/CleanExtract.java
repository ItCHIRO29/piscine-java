package CleanExtract;

import java.util.Arrays;

public class CleanExtract {

    public static String extract(String input) {
        if (input == null || input.isEmpty()) {
            return "";
        }

        String[] parts = input.split("\\|");
        System.out.println(Arrays.toString(parts));

        String result = "";
        for (String part : parts) {
            part = part.trim();
            int firstDot = part.indexOf('.');
            int lastDot = part.lastIndexOf('.');
            
            if (firstDot != -1 && lastDot != -1) {
                String extracted = "";
                if (lastDot > firstDot) {
                    extracted = part.substring(firstDot + 1, lastDot).trim();
                } else if (part.length() >= firstDot) {
                    extracted = part.substring(firstDot + 1).trim();
                }
                if (!extracted.isEmpty()) {
                    if (!result.isEmpty()) {
                        result += " ";
                    }
                    result += extracted;
                }
                // if (!extracted.isEmpty()) {
                // if (!result.isEmpty()) {
                // result += " ";
                // }
                // result += extracted;
                // }
            } else {
                result += part;
            }
        }

        return result;
    }

    public static void main(String[] args) {
        String input2 = "   The  |. quick brown. | what do you ..| .fox .|. Jumps over the lazy dog. .";
        String input1 = "  | Who am .I  | .love coding,  |  |.  Coding is fun . | ...  ";
        System.out.println(extract(input1)); // Output: first second third.word
        System.out.println(extract(input2)); // Output: first second third.word
    }
}
