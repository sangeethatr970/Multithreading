package filehandling;

import java.io.IOException;
import java.nio.file.*;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.List;

/**
 * NIO File Example (java.nio)
 * Demonstrates modern file operations using java.nio.file package
 */
public class NIOFileExample {
    
    public static void main(String[] args) {
        System.out.println("=== NIO File Example (java.nio) ===\n");
        
        // 1. Creating Path objects
        System.out.println("1. Creating Path objects:");
        Path filePath = Paths.get("nio_example.txt");
        Path dirPath = Paths.get("nio_test_dir");
        Path absolutePath = filePath.toAbsolutePath();
        
        System.out.println("   File path: " + filePath);
        System.out.println("   Absolute path: " + absolutePath);
        System.out.println("   Directory path: " + dirPath);
        
        // 2. Writing to file using Files.write()
        System.out.println("\n2. Writing to file using Files.write():");
        try {
            String content = "Hello from NIO!\nThis is a modern way to handle files.\n" +
                           "NIO provides better performance and cleaner API.";
            Files.write(filePath, content.getBytes());
            System.out.println("   Content written to " + filePath);
        } catch (IOException e) {
            System.err.println("Error writing file: " + e.getMessage());
        }
        
        // 3. Reading file using Files.readAllLines()
        System.out.println("\n3. Reading file using Files.readAllLines():");
        try {
            List<String> lines = Files.readAllLines(filePath);
            System.out.println("   File contains " + lines.size() + " lines:");
            for (int i = 0; i < lines.size(); i++) {
                System.out.println("   " + (i + 1) + ": " + lines.get(i));
            }
        } catch (IOException e) {
            System.err.println("Error reading file: " + e.getMessage());
        }
        
        // 4. Reading file as bytes using Files.readAllBytes()
        System.out.println("\n4. Reading file as bytes using Files.readAllBytes():");
        try {
            byte[] bytes = Files.readAllBytes(filePath);
            System.out.println("   File size: " + bytes.length + " bytes");
            System.out.println("   Content: " + new String(bytes));
        } catch (IOException e) {
            System.err.println("Error reading file: " + e.getMessage());
        }
        
        // 5. File operations
        System.out.println("\n5. File operations:");
        try {
            System.out.println("   File exists: " + Files.exists(filePath));
            System.out.println("   Is regular file: " + Files.isRegularFile(filePath));
            System.out.println("   Is directory: " + Files.isDirectory(filePath));
            System.out.println("   Is readable: " + Files.isReadable(filePath));
            System.out.println("   Is writable: " + Files.isWritable(filePath));
            System.out.println("   File size: " + Files.size(filePath) + " bytes");
        } catch (IOException e) {
            System.err.println("Error checking file: " + e.getMessage());
        }
        
        // 6. Creating directory
        System.out.println("\n6. Creating directory:");
        try {
            if (!Files.exists(dirPath)) {
                Files.createDirectory(dirPath);
                System.out.println("   Directory created: " + dirPath);
            } else {
                System.out.println("   Directory already exists: " + dirPath);
            }
        } catch (IOException e) {
            System.err.println("Error creating directory: " + e.getMessage());
        }
        
        // 7. Copying file
        System.out.println("\n7. Copying file:");
        Path copyPath = Paths.get("nio_example_copy.txt");
        try {
            Files.copy(filePath, copyPath, StandardCopyOption.REPLACE_EXISTING);
            System.out.println("   File copied to: " + copyPath);
        } catch (IOException e) {
            System.err.println("Error copying file: " + e.getMessage());
        }
        
        // 8. Moving/Renaming file
        System.out.println("\n8. Moving/Renaming file:");
        Path movedPath = Paths.get("nio_example_renamed.txt");
        try {
            Files.move(copyPath, movedPath, StandardCopyOption.REPLACE_EXISTING);
            System.out.println("   File moved/renamed to: " + movedPath);
        } catch (IOException e) {
            System.err.println("Error moving file: " + e.getMessage());
        }
        
        // 9. Walking directory tree
        System.out.println("\n9. Walking directory tree:");
        try {
            Files.walkFileTree(dirPath, new SimpleFileVisitor<Path>() {
                @Override
                public FileVisitResult visitFile(Path file, BasicFileAttributes attrs) {
                    System.out.println("   File: " + file);
                    return FileVisitResult.CONTINUE;
                }
                
                @Override
                public FileVisitResult preVisitDirectory(Path dir, BasicFileAttributes attrs) {
                    System.out.println("   Directory: " + dir);
                    return FileVisitResult.CONTINUE;
                }
            });
        } catch (IOException e) {
            System.err.println("Error walking directory: " + e.getMessage());
        }
        
        // 10. Cleanup
        System.out.println("\n10. Cleanup:");
        try {
            Files.deleteIfExists(filePath);
            Files.deleteIfExists(movedPath);
            Files.deleteIfExists(dirPath);
            System.out.println("   Files and directories deleted");
        } catch (IOException e) {
            System.err.println("Error deleting files: " + e.getMessage());
        }
    }
}

