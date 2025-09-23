import java.io.File;

public class FileSearch {

    /**
     * Recursively searches for a file with the given fileName starting from the "documents" folder
     * in the current working directory.
     * 
     * @param fileName the name of the file to search for
     * @return the absolute path of the file if found, otherwise null
     */
    public static String searchFile(String fileName) {
        File rootDir = new File("documents");  // starting point

        if (!rootDir.exists() || !rootDir.isDirectory()) {
            System.out.println("The 'documents' folder does not exist in the current directory.");
            return null;
        }

        return searchFileRecursive(rootDir, fileName);
    }

    private static String searchFileRecursive(File directory, String fileName) {
        File[] files = directory.listFiles();

        if (files == null) return null;

        for (File file : files) {
            if (file.isDirectory()) {
                String found = searchFileRecursive(file, fileName);
                if (found != null) {
                    return found;
                }
            } else if (file.getName().equals(fileName)) {
                return file.getAbsolutePath();
            }
        }

        return null;  // not found in this directory or subdirectories
    }

}
