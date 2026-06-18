//pemajurmey

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class ConfigLoader {
    public static void main(String[] args) {
        try {
            readConfig();
        } catch (FileNotFoundException e) {
            System.out.println("config.txt not found. Creating default configuration...");
            createDefaultConfig();
        }
    }

    static void readConfig() throws FileNotFoundException {
        File file = new File("config.txt");
        Scanner sc = new Scanner(file); // throws FileNotFoundException if missing
        System.out.println("Loaded config.txt:");
        while (sc.hasNextLine()) {
            System.out.println(sc.nextLine());
        }
        sc.close();
    }

    static void createDefaultConfig() {
        try (FileWriter fw = new FileWriter("config.txt")) {
            fw.write("theme=default\n");
            fw.write("volume=70\n");
            fw.write("language=en\n");
            System.out.println("Default config.txt created.");
        } catch (IOException e) {
            System.out.println("Failed to create default config: " + e.getMessage());
        }
    }
}
