package productionline;

import java.io.*;
import java.nio.file.*;
import java.util.ArrayList;

/**
 * Step 21 - ProcessFiles class
 * Creates directory and file structure for storing production test results.
 * Writes employee info and product list to TestResults.txt in LineTests directory.
 */
public class ProcessFiles {

    private Path p;
    private Path p2;
    private Path p3;

    public ProcessFiles() {
        p = Paths.get("LineTests");
        p2 = Paths.get("TestResults.txt");
        p3 = p.resolve(p2);
        CreateDirectory();
    }

    private void CreateDirectory() {
        try {
            if (!Files.exists(p)) {
                Files.createDirectories(p);
                System.out.println("Created directory: " + p.toAbsolutePath());
            }
            if (!Files.exists(p3)) {
                Files.createFile(p3);
                System.out.println("Created file: " + p3.toAbsolutePath());
            }
        } catch (IOException e) {
            System.out.println("Error creating directory/file: " + e.getMessage());
        }
    }

    // Write employee info to file (append mode)
    public void WriteFile(EmployeeInfo emp) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(p3.toFile(), true))) {
            writer.write("=== Employee Info ===\n");
            writer.write(emp.toString() + "\n\n");
        }
    }

    // Write product list to file (append mode)
    public void WriteFile(ArrayList<Product> products) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(p3.toFile(), true))) {
            writer.write("=== Production Line Items ===\n");
            for (Product prod : products) {
                writer.write(prod.toString() + "\n");
                writer.write("--------------------\n");
            }
            writer.write("\n");
        }
    }

    public Path getFilePath() {
        return p3;
    }
}
