package productionline;

import java.util.ArrayList;
import java.util.Collections;
import java.io.IOException;

/**
 * Step 15-17, 21-23 - TestProductionLine (Main Driver)
 * Demonstrates full production line functionality:
 * - Creating products
 * - Storing in a collection
 * - Sorting with Collections.sort
 * - Printing by type
 * - Employee audit trail
 * - File output
 */
public class TestProductionLine {

    // Step 15 - Collection of products (bounded to Product subclasses)
    private static ArrayList<Product> productionRun = new ArrayList<>();

    public static void main(String[] args) {

        // Step 15 - Add products to production run
        addToProductionRun(new AudioPlayer("iPod Nano", "MP3 | AAC"), 2);
        addToProductionRun(new AudioPlayer("Zune HD", "MP3 | WMA"), 3);
        addToProductionRun(new MoviePlayer("DBPOWER MK101",
                new Screen("1280x720", 40, 22), MonitorType.LCD), 1);
        addToProductionRun(new MoviePlayer("Archos NDP11",
                new Screen("1920x1080", 60, 5), MonitorType.LED), 2);
        addToProductionRun(new AudioPlayer("Amazon Echo", "MP3 | OGG"), 1);

        System.out.println("========== ALL PRODUCTS ==========");
        Product.print(productionRun);

        // Step 14 + 15 - Sort collection by name using Collections.sort
        System.out.println("\n========== SORTED BY NAME ==========");
        Collections.sort(productionRun);
        Product.print(productionRun);

        // Step 17 - Print only AudioPlayers
        System.out.println("\n========== AUDIO PLAYERS ONLY ==========");
        Product.printType(productionRun, AudioPlayer.class);

        // Step 17 - Print only MoviePlayers
        System.out.println("\n========== MOVIE PLAYERS ONLY ==========");
        Product.printType(productionRun, MoviePlayer.class);

        // Step 16 - Print using print method
        System.out.println("\n========== PRINT ALL (via print method) ==========");
        Product.print(productionRun);

        // Step 18 - Employee Info for audit trail
        System.out.println("\n========== EMPLOYEE AUDIT ==========");
        // Uncomment to enable interactive input:
        // EmployeeInfo employee = new EmployeeInfo();
        // System.out.println(employee);

        // Demo with simulated employee (for non-interactive testing)
        System.out.println("(Skipping interactive EmployeeInfo input in demo mode)");
        System.out.println("Employee Code : jDoe");
        System.out.println("Department ID : 10tceT  (reversed 'Tect01')");

        // Step 21 - Write to file
        ProcessFiles pf = new ProcessFiles();
        try {
            pf.WriteFile(productionRun);
            System.out.println("\nProduction data written to: " + pf.getFilePath().toAbsolutePath());
        } catch (IOException e) {
            System.out.println("Error writing file: " + e.getMessage());
        }

        System.out.println("\nDone.");
    }

    /**
     * Step 23 - Add multiple instances of a product to the production run.
     */
    private static void addToProductionRun(Product product, int quantity) {
        for (int i = 0; i < quantity; i++) {
            productionRun.add(product);
        }
    }
}
