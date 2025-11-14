package filehandling;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

/**
 * Byte Stream Example (java.io)
 * Demonstrates reading and writing binary data using FileInputStream and FileOutputStream
 */
public class ByteStreamExample {
    
    public static void main(String[] args) {
        System.out.println("=== Byte Stream Example (java.io) ===\n");
        
        String fileName = "binary.dat";
        
        // Writing binary data to file
        System.out.println("1. Writing binary data to file:");
        try (FileOutputStream fos = new FileOutputStream(fileName)) {
            // Write some bytes
            byte[] data = {65, 66, 67, 68, 69, 70, 71, 72}; // A-H in ASCII
            fos.write(data);
            System.out.println("   Written " + data.length + " bytes to " + fileName);
            
            // Write a string as bytes
            String text = "\nHello from ByteStream!";
            fos.write(text.getBytes());
            System.out.println("   Written text: " + text);
            
        } catch (IOException e) {
            System.err.println("Error writing file: " + e.getMessage());
            return;
        }
        
        // Reading binary data from file (byte by byte)
        System.out.println("\n2. Reading file byte by byte:");
        try (FileInputStream fis = new FileInputStream(fileName)) {
            int byteValue;
            System.out.print("   Bytes: ");
            while ((byteValue = fis.read()) != -1) {
                System.out.print(byteValue + " ");
            }
            System.out.println();
        } catch (IOException e) {
            System.err.println("Error reading file: " + e.getMessage());
        }
        
        // Reading binary data into byte array
        System.out.println("\n3. Reading file into byte array:");
        try (FileInputStream fis = new FileInputStream(fileName)) {
            byte[] buffer = new byte[1024];
            int bytesRead = fis.read(buffer);
            System.out.println("   Bytes read: " + bytesRead);
            System.out.print("   Content as bytes: ");
            for (int i = 0; i < bytesRead; i++) {
                System.out.print(buffer[i] + " ");
            }
            System.out.println();
            System.out.println("   Content as string: " + new String(buffer, 0, bytesRead));
        } catch (IOException e) {
            System.err.println("Error reading file: " + e.getMessage());
        }
        
        // Copying a file using byte streams
        System.out.println("\n4. Copying file using byte streams:");
        String copyFileName = "binary_copy.dat";
        try (FileInputStream fis = new FileInputStream(fileName);
             FileOutputStream fos = new FileOutputStream(copyFileName)) {
            
            byte[] buffer = new byte[1024];
            int bytesRead;
            int totalBytes = 0;
            
            while ((bytesRead = fis.read(buffer)) != -1) {
                fos.write(buffer, 0, bytesRead);
                totalBytes += bytesRead;
            }
            
            System.out.println("   Copied " + totalBytes + " bytes from " + 
                fileName + " to " + copyFileName);
            
        } catch (IOException e) {
            System.err.println("Error copying file: " + e.getMessage());
        }
        
        // Verify the copy
        System.out.println("\n5. Verifying copy:");
        try (FileInputStream fis1 = new FileInputStream(fileName);
             FileInputStream fis2 = new FileInputStream(copyFileName)) {
            
            boolean filesMatch = true;
            int byte1, byte2;
            
            while ((byte1 = fis1.read()) != -1) {
                byte2 = fis2.read();
                if (byte1 != byte2) {
                    filesMatch = false;
                    break;
                }
            }
            
            if (filesMatch && fis2.read() == -1) {
                System.out.println("   Files match! Copy successful.");
            } else {
                System.out.println("   Files do not match!");
            }
            
        } catch (IOException e) {
            System.err.println("Error verifying copy: " + e.getMessage());
        }
        
        // Cleanup
        System.out.println("\n6. Cleanup:");
        java.io.File file1 = new java.io.File(fileName);
        java.io.File file2 = new java.io.File(copyFileName);
        if (file1.delete()) {
            System.out.println("   Deleted: " + fileName);
        }
        if (file2.delete()) {
            System.out.println("   Deleted: " + copyFileName);
        }
    }
}

