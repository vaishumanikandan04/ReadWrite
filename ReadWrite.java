import java.io.*;

public class NotesApp {
    public static void main(String[] args) {
        String fileName = "C:\\Users\\YourUserName\\Desktop\\notes.txt";

        // Writing to file
        try (FileWriter writer = new FileWriter(fileName)) {
            writer.write("Java File I/O Example\n");
            writer.write("This note is saved using FileWriter.\n");
            writer.write("Reading will be done using BufferedReader.");
            System.out.println("Notes written successfully!");
        } catch (IOException e) {
            System.out.println("Error writing to file: " + e.getMessage());
        }

        // Reading from file
        System.out.println("\nReading from file:");
        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }
}
