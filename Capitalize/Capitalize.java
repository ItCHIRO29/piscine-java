// package Capitalize;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class Capitalize {
    public static void capitalize(String[] args) throws IOException {
        if (args.length != 2) {
            return;
        }
        try (
                BufferedReader reader = new BufferedReader(new FileReader(args[0]));
                BufferedWriter writer = new BufferedWriter(new FileWriter(args[1]))) {
            int c;
            boolean capitalizeNext = true;

            while ((c = reader.read()) != -1) {
                char ch = (char) c;
                if (Character.isWhitespace(ch)) {
                    capitalizeNext = true;
                    writer.write(ch);
                } else if (capitalizeNext) {
                    writer.write(Character.toUpperCase(ch));
                    capitalizeNext = false;
                } else {
                    writer.write(Character.toLowerCase(ch));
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
