package virtualvista.util;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Concrete utility class responsible for low-level file I/O operations.
 * Demonstrates: File Handling, BufferedReader/BufferedWriter, Exception Handling (try-catch-finally or try-with-resources), and robust path resolution.
 */
public class FileManager {

    /**
     * Ensures that the specified file and its parent directories exist.
     */
    public static void ensureFileExists(String filePath) {
        try {
            File file = new File(filePath);
            File parent = file.getParentFile();
            if (parent != null && !parent.exists()) {
                parent.mkdirs();
            }
            if (!file.exists()) {
                file.createNewFile();
            }
        } catch (IOException e) {
            System.err.println("[FileManager Error] Could not create file: " + filePath + " -> " + e.getMessage());
        }
    }

    /**
     * Reads all non-empty lines from the given file path.
     */
    public static List<String> readLines(String filePath) {
        List<String> lines = new ArrayList<>();
        ensureFileExists(filePath);

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (!line.isEmpty()) {
                    lines.add(line);
                }
            }
        } catch (IOException e) {
            System.err.println("[FileManager Error] Failed to read from " + filePath + ": " + e.getMessage());
        }
        return lines;
    }

    /**
     * Appends a single line of text to the given file.
     */
    public static boolean appendLine(String filePath, String line) {
        ensureFileExists(filePath);
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath, true))) {
            writer.write(line);
            writer.newLine();
            return true;
        } catch (IOException e) {
            System.err.println("[FileManager Error] Failed to append to " + filePath + ": " + e.getMessage());
            return false;
        }
    }

    /**
     * Overwrites the target file with the entire provided list of lines.
     */
    public static boolean writeAllLines(String filePath, List<String> lines) {
        ensureFileExists(filePath);
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath, false))) {
            for (String line : lines) {
                writer.write(line);
                writer.newLine();
            }
            return true;
        } catch (IOException e) {
            System.err.println("[FileManager Error] Failed to write lines to " + filePath + ": " + e.getMessage());
            return false;
        }
    }
}
