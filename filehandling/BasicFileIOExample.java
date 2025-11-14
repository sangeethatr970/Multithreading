package filehandling;

import java.io.File;
import java.io.IOException;

/**
 * Basic File Operations with java.io
 * Demonstrates fundamental file operations using the File class
 */
public class BasicFileIOExample {
    
    public static void main(String[] args) {
        System.out.println("=== Basic File Operations (java.io) ===\n");
        
        // Create a File object
        File file = new File("example.txt");
        File directory = new File("testDir");
        
        try {
            // 1. Check if file exists
            System.out.println("1. File Operations:");
            System.out.println("   File exists: " + file.exists());
            System.out.println("   File name: " + file.getName());
            System.out.println("   File path: " + file.getPath());
            System.out.println("   Absolute path: " + file.getAbsolutePath());
            System.out.println("   Is file: " + file.isFile());
            System.out.println("   Is directory: " + file.isDirectory());
            
            // 2. Create a new file
            System.out.println("\n2. Creating file:");
            if (file.createNewFile()) {
                System.out.println("   File created successfully: " + file.getName());
            } else {
                System.out.println("   File already exists");
            }
            
            // 3. File properties
            System.out.println("\n3. File Properties:");
            System.out.println("   File size: " + file.length() + " bytes");
            System.out.println("   Can read: " + file.canRead());
            System.out.println("   Can write: " + file.canWrite());
            System.out.println("   Is hidden: " + file.isHidden());
            
            // 4. Create directory
            System.out.println("\n4. Directory Operations:");
            if (directory.mkdir()) {
                System.out.println("   Directory created: " + directory.getName());
            } else {
                System.out.println("   Directory already exists or creation failed");
            }
            
            // 5. List files in current directory
            System.out.println("\n5. Files in current directory:");
            File currentDir = new File(".");
            String[] files = currentDir.list();
            if (files != null) {
                for (String fileName : files) {
                    File f = new File(fileName);
                    System.out.println("   " + fileName + 
                        (f.isDirectory() ? " [DIR]" : " [FILE]"));
                }
            }
            
            // 6. Delete file
            System.out.println("\n6. Cleanup:");
            if (file.delete()) {
                System.out.println("   File deleted: " + file.getName());
            }
            if (directory.delete()) {
                System.out.println("   Directory deleted: " + directory.getName());
            }
            
        } catch (IOException e) {
            System.err.println("Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}

