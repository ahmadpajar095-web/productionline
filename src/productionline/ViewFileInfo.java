package productionline;

import java.io.*;
import java.nio.file.*;

/**
 * Step 22 - ViewFileInfo
 * Reads and displays information from TestResults.txt.
 * Uses try block to handle missing file situations.
 */
public class ViewFileInfo {
    public static void main(String[] args) {
        try {
            Path path = Paths.get("LineTests", "TestResults.txt");
            System.out.println("=== Contents of " + path.toAbsolutePath() + " ===\n");

            BufferedReader reader = new BufferedReader(new FileReader(path.toFile()));
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
            reader.close();

        } catch (FileNotFoundException e) {
            System.out.println("File not found. No test results available yet.");
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }
}
