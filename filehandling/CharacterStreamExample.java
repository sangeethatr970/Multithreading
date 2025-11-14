package filehandling;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

/**
 * Character Stream Example (java.io)
 * Demonstrates reading and writing text files using FileReader and FileWriter
 */
public class CharacterStreamExample {
    
    public static void main(String[] args) {
        System.out.println("=== Character Stream Example (java.io) ===\n");
        
        String fileName = "sample.txt";
        String content = "Hello, World!\nThis is a sample text file.\n" +
                        "Character streams are used for text data.\n" +
                        "They handle character encoding automatically.";
        
        // Writing to file using FileWriter
        System.out.println("1. Writing to file using FileWriter:");
        try (FileWriter writer = new FileWriter(fileName)) {
            writer.write(content);
            System.out.println("   Content written to " + fileName);
        } catch (IOException e) {
            System.err.println("Error writing file: " + e.getMessage());
            return;
        }
        
        // Reading from file using FileReader (character by character)
        System.out.println("\n2. Reading file character by character:");
        try (FileReader reader = new FileReader(fileName)) {
            int character;
            System.out.print("   Content: ");
            while ((character = reader.read()) != -1) {
                System.out.print((char) character);
            }
            System.out.println();
        } catch (IOException e) {
            System.err.println("Error reading file: " + e.getMessage());
        }
        
        // Reading from file using FileReader (into char array)
        System.out.println("\n3. Reading file into char array:");
        try (FileReader reader = new FileReader(fileName)) {
            char[] buffer = new char[1024];
            int bytesRead;
            System.out.print("   Content: ");
            while ((bytesRead = reader.read(buffer)) != -1) {
                System.out.print(new String(buffer, 0, bytesRead));
            }
            System.out.println();
        } catch (IOException e) {
            System.err.println("Error reading file: " + e.getMessage());
        }
        
        // Appending to file
        System.out.println("\n4. Appending to file:");
        try (FileWriter writer = new FileWriter(fileName, true)) {
            writer.write("\n\nThis line was appended!");
            System.out.println("   Content appended to " + fileName);
        } catch (IOException e) {
            System.err.println("Error appending to file: " + e.getMessage());
        }
        
        // Read the updated file
        System.out.println("\n5. Reading updated file:");
        try (FileReader reader = new FileReader(fileName)) {
            int character;
            System.out.print("   Content: ");
            while ((character = reader.read()) != -1) {
                System.out.print((char) character);
            }
            System.out.println();
        } catch (IOException e) {
            System.err.println("Error reading file: " + e.getMessage());
        }
        
        // Cleanup
        System.out.println("\n6. Cleanup:");
        java.io.File file = new java.io.File(fileName);
        if (file.delete()) {
            System.out.println("   File deleted: " + fileName);
        }
    }
}

