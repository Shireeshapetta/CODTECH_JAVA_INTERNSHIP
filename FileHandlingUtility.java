import java.io.*;

public class FileHandlingUtility {

    public static void main(String[] args) {

        String fileName = "sample.txt";

        try {

            // Write to file
            FileWriter writer = new FileWriter(fileName);
            writer.write("Welcome to CODTECH Internship.\n");
            writer.write("This is Task 1 - File Handling Utility.\n");
            writer.close();

            System.out.println("Data written successfully.\n");

            // Read file
            System.out.println("File Content:");
            BufferedReader reader = new BufferedReader(new FileReader(fileName));

            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
            reader.close();

            // Modify file (append text)
            FileWriter appendWriter = new FileWriter(fileName, true);
            appendWriter.write("File modified successfully.\n");
            appendWriter.close();

            System.out.println("\nFile modified successfully.\n");

            // Read updated file
            System.out.println("Updated File Content:");

            BufferedReader updatedReader =
                    new BufferedReader(new FileReader(fileName));

            while ((line = updatedReader.readLine()) != null) {
                System.out.println(line);
            }

            updatedReader.close();

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}