package filehandling;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

/**
 * File I/O Comparison Example
 * Compares java.io and java.nio approaches for file operations
 */
public class FileComparisonExample {
    
    public static void main(String[] args) {
        System.out.println("=== File I/O Comparison: java.io vs java.nio ===\n");
        
        String ioFile = "io_example.txt";
        String nioFile = "nio_example.txt";
        String content = generateLargeContent(1000); // 1000 lines
        
        // 1. Writing comparison
        System.out.println("1. Writing Comparison:");
        long ioWriteTime = writeUsingIO(ioFile, content);
        long nioWriteTime = writeUsingNIO(nioFile, content);
        
        System.out.println("   java.io (FileWriter): " + ioWriteTime + " ms");
        System.out.println("   java.nio (Files.write): " + nioWriteTime + " ms");
        System.out.println("   Difference: " + Math.abs(ioWriteTime - nioWriteTime) + " ms");
        
        // 2. Reading comparison
        System.out.println("\n2. Reading Comparison:");
        long ioReadTime = readUsingIO(ioFile);
        long nioReadTime = readUsingNIO(nioFile);
        
        System.out.println("   java.io (BufferedReader): " + ioReadTime + " ms");
        System.out.println("   java.nio (Files.readAllLines): " + nioReadTime + " ms");
        System.out.println("   Difference: " + Math.abs(ioReadTime - nioReadTime) + " ms");
        
        // 3. Copying comparison
        System.out.println("\n3. Copying Comparison:");
        String ioCopy = "io_copy.txt";
        String nioCopy = "nio_copy.txt";
        
        long ioCopyTime = copyUsingIO(ioFile, ioCopy);
        long nioCopyTime = copyUsingNIO(nioFile, nioCopy);
        
        System.out.println("   java.io (Buffered streams): " + ioCopyTime + " ms");
        System.out.println("   java.nio (Files.copy): " + nioCopyTime + " ms");
        System.out.println("   Difference: " + Math.abs(ioCopyTime - nioCopyTime) + " ms");
        
        // 4. Summary
        System.out.println("\n4. Summary:");
        System.out.println("   java.io advantages:");
        System.out.println("   - Simple and straightforward API");
        System.out.println("   - Good for small to medium files");
        System.out.println("   - Well-established and widely used");
        System.out.println();
        System.out.println("   java.nio advantages:");
        System.out.println("   - More efficient for large files");
        System.out.println("   - Modern, cleaner API");
        System.out.println("   - Better path handling");
        System.out.println("   - Non-blocking I/O support");
        System.out.println("   - Channel-based operations");
        
        // Cleanup
        System.out.println("\n5. Cleanup:");
        cleanup(ioFile, nioFile, ioCopy, nioCopy);
    }
    
    private static String generateLargeContent(int lines) {
        StringBuilder sb = new StringBuilder();
        for (int i = 1; i <= lines; i++) {
            sb.append("Line ").append(i).append(": This is a sample line for testing file I/O performance.\n");
        }
        return sb.toString();
    }
    
    private static long writeUsingIO(String fileName, String content) {
        long start = System.currentTimeMillis();
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
            writer.write(content);
        } catch (IOException e) {
            System.err.println("Error: " + e.getMessage());
        }
        return System.currentTimeMillis() - start;
    }
    
    private static long writeUsingNIO(String fileName, String content) {
        long start = System.currentTimeMillis();
        try {
            Files.write(Paths.get(fileName), content.getBytes());
        } catch (IOException e) {
            System.err.println("Error: " + e.getMessage());
        }
        return System.currentTimeMillis() - start;
    }
    
    private static long readUsingIO(String fileName) {
        long start = System.currentTimeMillis();
        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = reader.readLine()) != null) {
                // Process line (just reading for comparison)
            }
        } catch (IOException e) {
            System.err.println("Error: " + e.getMessage());
        }
        return System.currentTimeMillis() - start;
    }
    
    private static long readUsingNIO(String fileName) {
        long start = System.currentTimeMillis();
        try {
            Files.readAllLines(Paths.get(fileName));
        } catch (IOException e) {
            System.err.println("Error: " + e.getMessage());
        }
        return System.currentTimeMillis() - start;
    }
    
    private static long copyUsingIO(String source, String dest) {
        long start = System.currentTimeMillis();
        try (BufferedReader reader = new BufferedReader(new FileReader(source));
             BufferedWriter writer = new BufferedWriter(new FileWriter(dest))) {
            
            String line;
            while ((line = reader.readLine()) != null) {
                writer.write(line);
                writer.newLine();
            }
        } catch (IOException e) {
            System.err.println("Error: " + e.getMessage());
        }
        return System.currentTimeMillis() - start;
    }
    
    private static long copyUsingNIO(String source, String dest) {
        long start = System.currentTimeMillis();
        try {
            Files.copy(Paths.get(source), Paths.get(dest), 
                      java.nio.file.StandardCopyOption.REPLACE_EXISTING);
        } catch (IOException e) {
            System.err.println("Error: " + e.getMessage());
        }
        return System.currentTimeMillis() - start;
    }
    
    private static void cleanup(String... files) {
        for (String file : files) {
            try {
                Files.deleteIfExists(Paths.get(file));
                System.out.println("   Deleted: " + file);
            } catch (IOException e) {
                // Ignore
            }
        }
    }
}

