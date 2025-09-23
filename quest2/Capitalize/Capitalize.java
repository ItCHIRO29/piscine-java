// package Capitalize;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.StringTokenizer;

public class Capitalize {
    public static void capitalize(String[] args) throws IOException {
        if (args.length != 2) {
            return;
        }
        try (
                BufferedReader reader = new BufferedReader(new FileReader(args[0]));
                BufferedWriter writer = new BufferedWriter(new FileWriter(args[1]))) {
            String line;
            while ((line = reader.readLine()) != null) {

                StringTokenizer tokenizer = new StringTokenizer(line);
                StringBuilder res = new StringBuilder();

                while (tokenizer.hasMoreTokens()) {
                    String word = tokenizer.nextToken();
                    if (!word.isEmpty()) {

                        res.append(Character.toUpperCase(word.charAt(0)));
                        if (word.length() > 1) {
                            res.append(word.substring(1).toLowerCase());
                        }
                        res.append(' ');
                    }
                }

                if (res.length() > 0) {
                    res.setLength(res.length() - 1);
                    writer.write(res.toString());
                    writer.newLine();
                }
            }
        }
    }
    // if (args.length < 2 || args.length > 2) {
    // return;
    // }
    // String infilename = args[0];
    // String outfilename = args[1];
    // try (InputStream in = new FileInputStream(infilename);
    // OutputStream out = new FileOutputStream(outfilename)) {
    // byte[] buf = new byte[4096];
    // int bytesRead;
    // while ((bytesRead = in.read(buf)) != -1) {
    // out.write(buf, 0, bytesRead);
    // System.out.write(buf, 0, bytesRead);
    // }
    // System.out.flush();
    // }
    // }

    public static void main(String[] args) throws IOException {
        Capitalize.capitalize(new String[] { "input", "output" });
        String expectedResult = new String(Files.readAllBytes(Paths.get("result")));
        String userOutput = new String(Files.readAllBytes(Paths.get("output")));
        System.out.println(expectedResult.equals(userOutput));
    }
}
