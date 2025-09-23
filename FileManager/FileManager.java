// package FileManager;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

public class FileManager {
    public static void createFile(String fileName, String content) throws IOException {
        File file = new File(fileName);
        boolean done = file.createNewFile();
        if (!done) {
            // System.out.println("Failed to created " + fileName);
            return;
        }
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
            writer.write(content);
            writer.newLine();
        } catch (IOException e) {
            System.out.println("An error occurred.");
            // e.printStackTrace();
        }
    }

    public static String getContentFile(String fileName) throws IOException {
        if (fileName.isEmpty()) {
            return "";
        }
        StringBuilder res = new StringBuilder() ;
        try (FileInputStream f = new FileInputStream(fileName)) {
            byte[] buf = new byte[4096];
            int bytesRead;
            while ((bytesRead = f.read(buf)) != -1) {
                // System.out.write(buf, 0, bytesRead);
                String words = new String(buf, 0, bytesRead, StandardCharsets.UTF_8);
                res.append(words.trim());
            }
            // System.out.flush();
        }
        return res.toString();
    }

    public static void deleteFile(String fileName) {
        File file = new File(fileName);
        file.delete();
        // if (!done) {
        // return;
        // }
    }

    public static void main(String[] args) throws IOException {
        FileManager.createFile("file.txt", "Lorem ipsuuuuuuuuuuuum");
        System.out.println(FileManager.getContentFile("file.txt"));
        // FileManager.deleteFile("file.txt");
    }
}
