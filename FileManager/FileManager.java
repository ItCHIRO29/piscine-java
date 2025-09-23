import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

public class FileManager {

    public static void createFile(String fileName, String content) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
            writer.write(content);
            writer.newLine();
        } catch (IOException e) {
            System.out.println("An error occurred while writing to the file: " + fileName);
            // e.printStackTrace();
        }
    }

    public static String getContentFile(String fileName) throws IOException {
        if (fileName == null || fileName.isEmpty()) {
            return "";
        }
        StringBuilder res = new StringBuilder();
        try (FileInputStream f = new FileInputStream(fileName)) {
            byte[] buf = new byte[4096];
            int bytesRead;
            while ((bytesRead = f.read(buf)) != -1) {
                String chunk = new String(buf, 0, bytesRead, StandardCharsets.UTF_8);
                res.append(chunk);
            }
        }
        return res.toString();
    }

    public static boolean deleteFile(String fileName) {
        File file = new File(fileName);
        boolean deleted = file.delete();
        if (!deleted) {
            System.out.println("Failed to delete file: " + fileName);
        }
        return deleted;
    }

    public static void main(String[] args) throws IOException {
        createFile("file.txt", "Lorem ipsuuuuuuuuuuuum");
        System.out.println(getContentFile("file.txt"));
        // deleteFile("file.txt");
    }
}
