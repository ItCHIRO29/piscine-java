// package CatInFile;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.ByteArrayInputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.file.Files;
import java.nio.file.Paths;

public class CatInFile {
    public static void cat(String[] args) throws IOException {
        for (String file : args) {

            try (BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
                    BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
                System.out.println("Enter the file content: ");
                String line;
                while ((line = reader.readLine()) != null) {
                    writer.write(line);
                    writer.newLine();
                }

            } catch (Exception e) {
                System.err.println("File not found" + file);
            }
        }
    }

    public static void main(String[] args) throws IOException {
        String input = "input file test\n";
        ByteArrayInputStream in = new ByteArrayInputStream(input.getBytes());
        System.setIn(in);
        CatInFile.cat(new String[] { "output.txt" });
        String fileContent = new String(Files.readAllBytes(Paths.get("output.txt")));
        System.out.println(fileContent.equals(input));
    }
}
