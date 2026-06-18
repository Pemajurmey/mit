//pemajurmey

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class LogFileReader {
    public static void main(String[] args) {
        String fileName = "server.log";
        createSampleLogIfMissing(fileName);

        ArrayList<String> errorLines = new ArrayList<>();

        try (Scanner sc = new Scanner(new File(fileName))) {
            while (sc.hasNextLine()) {
                String line = sc.nextLine();
                if (line.contains("ERROR")) {
                    errorLines.add(line);
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("Log file not found: " + e.getMessage());
        }

        System.out.println("Error entries found:");
        for (String line : errorLines) {
            System.out.println(line);
        }
    }

    private static void createSampleLogIfMissing(String fileName) {
        File file = new File(fileName);
        if (!file.exists()) {
            try (FileWriter fw = new FileWriter(file)) {
                fw.write("INFO: Server started\n");
                fw.write("ERROR: Connection timeout\n");
                fw.write("INFO: Request processed\n");
                fw.write("ERROR: Null pointer exception in module X\n");
                fw.write("WARNING: High memory usage\n");
            } catch (IOException e) {
                System.out.println("Could not create sample log: " + e.getMessage());
            }
        }
    }
}
