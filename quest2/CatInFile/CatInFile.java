// package CatInFile;

import java.io.ByteArrayInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Paths;

public class CatInFile {
    public static void cat(String[] args) throws IOException {
        // for (String file : args) {

        // try (BufferedReader reader = new BufferedReader(new
        // InputStreamReader(System.in));
        // BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
        // String line;
        // while ((line = reader.readLine()) != null) {
        // writer.write(line);
        // // writer.newLine();
        // }

        // } catch (Exception e) {
        // System.err.println("File not found" + file);
        // }
        // }
        if (args.length == 0) {
            return;
        }
        String filename = args[0];
        try (InputStream in = System.in;
                FileOutputStream f = new FileOutputStream(filename)) {
            byte[] buf = new byte[4096];
            int bytesRead;
            while ((bytesRead = in.read(buf)) != -1) {
                f.write(buf, 0, bytesRead);
                System.out.write(buf, 0, bytesRead);
            }
            System.out.flush();
        }
    }

    public static void main(String[] args) throws IOException {
        String input = "input file test\n";
        ByteArrayInputStream in = new ByteArrayInputStream(input.getBytes());
        System.setIn(in);
        CatInFile.cat(new String[] { "output" });
        String fileContent = new String(Files.readAllBytes(Paths.get("output")));
        System.out.println(fileContent.equals(input));
    }
}
