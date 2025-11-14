package filehandling;

import java.io.*;

/**
 * Buffered I/O Example (java.io)
 * Demonstrates using buffered streams for efficient I/O operations
 */
public class BufferedIOExample {
    
    public static void main(String[] args) {
        System.out.println("=== Buffered I/O Example (java.io) ===\n");
        
        String fileName = "buffered_example.txt";
        String[] lines = {
            "Line 1: Buffered streams improve I/O performance",
            "Line 2: They use an internal buffer to reduce system calls",
            "Line 3: BufferedReader reads data in chunks",
            "Line 4: BufferedWriter writes data in chunks",
            "Line 5: This is more efficient than reading/writing one byte at a time"
        };
        
        // Writing using BufferedWriter
        System.out.println("1. Writing using BufferedWriter:");
        try (BufferedWriter writer = new BufferedWriter(
                new FileWriter(fileName))) {
            
            for (String line : lines) {
                writer.write(line);
                writer.newLine(); // Platform-independent line separator
            }
            writer.flush(); // Ensure data is written
            System.out.println("   Written " + lines.length + " lines to " + fileName);
            
        } catch (IOException e) {
            System.err.println("Error writing file: " + e.getMessage());
            return;
        }
        
        // Reading using BufferedReader (line by line)
        System.out.println("\n2. Reading using BufferedReader (line by line):");
        try (BufferedReader reader = new BufferedReader(
                new FileReader(fileName))) {
            
            String line;
            int lineNumber = 1;
            while ((line = reader.readLine()) != null) {
                System.out.println("   " + lineNumber + ": " + line);
                lineNumber++;
            }
            
        } catch (IOException e) {
            System.err.println("Error reading file: " + e.getMessage());
        }
        
        // Buffered byte streams
        System.out.println("\n3. Using BufferedInputStream and BufferedOutputStream:");
        String binaryFile = "buffered_binary.dat";
        
        // Write using BufferedOutputStream
        try (BufferedOutputStream bos = new BufferedOutputStream(
                new FileOutputStream(binaryFile))) {
            
            byte[] data = new byte[1000];
            for (int i = 0; i < data.length; i++) {
                data[i] = (byte) (i % 256);
            }
            
            bos.write(data);
            bos.flush();
            System.out.println("   Written " + data.length + " bytes to " + binaryFile);
            
        } catch (IOException e) {
            System.err.println("Error writing file: " + e.getMessage());
        }
        
        // Read using BufferedInputStream
        try (BufferedInputStream bis = new BufferedInputStream(
                new FileInputStream(binaryFile))) {
            
            byte[] buffer = new byte[1024];
            int bytesRead = bis.read(buffer);
            System.out.println("   Read " + bytesRead + " bytes from " + binaryFile);
            System.out.println("   First 10 bytes: ");
            for (int i = 0; i < Math.min(10, bytesRead); i++) {
                System.out.print("   " + buffer[i] + " ");
            }
            System.out.println();
            
        } catch (IOException e) {
            System.err.println("Error reading file: " + e.getMessage());
        }
        
        // Performance comparison (demonstration)
        System.out.println("\n4. Performance Note:");
        System.out.println("   Buffered streams are faster because:");
        System.out.println("   - They reduce the number of system calls");
        System.out.println("   - They read/write data in larger chunks");
        System.out.println("   - They minimize disk access operations");
        
        // Cleanup
        System.out.println("\n5. Cleanup:");
        java.io.File file1 = new java.io.File(fileName);
        java.io.File file2 = new java.io.File(binaryFile);
        if (file1.delete()) {
            System.out.println("   Deleted: " + fileName);
        }
        if (file2.delete()) {
            System.out.println("   Deleted: " + binaryFile);
        }
    }
}

