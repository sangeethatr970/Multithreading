package filehandling;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;

/**
 * NIO Channel Example (java.nio)
 * Demonstrates using FileChannel and ByteBuffer for efficient file I/O
 */
public class NIOChannelExample {
    
    public static void main(String[] args) {
        System.out.println("=== NIO Channel Example (java.nio) ===\n");
        
        String fileName = "channel_example.txt";
        
        // 1. Writing to file using FileChannel
        System.out.println("1. Writing to file using FileChannel:");
        try (FileChannel writeChannel = FileChannel.open(
                Paths.get(fileName),
                StandardOpenOption.CREATE,
                StandardOpenOption.WRITE,
                StandardOpenOption.TRUNCATE_EXISTING)) {
            
            String content = "Hello from FileChannel!\n" +
                           "Channels provide a direct connection to I/O devices.\n" +
                           "ByteBuffer is used to transfer data efficiently.";
            
            ByteBuffer buffer = ByteBuffer.allocate(1024);
            buffer.put(content.getBytes());
            buffer.flip(); // Prepare buffer for reading
            
            int bytesWritten = writeChannel.write(buffer);
            System.out.println("   Written " + bytesWritten + " bytes to " + fileName);
            
        } catch (IOException e) {
            System.err.println("Error writing file: " + e.getMessage());
            return;
        }
        
        // 2. Reading from file using FileChannel
        System.out.println("\n2. Reading from file using FileChannel:");
        try (FileChannel readChannel = FileChannel.open(
                Paths.get(fileName),
                StandardOpenOption.READ)) {
            
            ByteBuffer buffer = ByteBuffer.allocate(1024);
            int bytesRead = readChannel.read(buffer);
            
            buffer.flip(); // Prepare buffer for reading
            byte[] data = new byte[bytesRead];
            buffer.get(data);
            
            System.out.println("   Read " + bytesRead + " bytes");
            System.out.println("   Content: " + new String(data));
            
        } catch (IOException e) {
            System.err.println("Error reading file: " + e.getMessage());
        }
        
        // 3. Copying file using channels
        System.out.println("\n3. Copying file using channels:");
        String copyFileName = "channel_example_copy.txt";
        try (FileChannel sourceChannel = FileChannel.open(
                Paths.get(fileName),
                StandardOpenOption.READ);
             FileChannel destChannel = FileChannel.open(
                Paths.get(copyFileName),
                StandardOpenOption.CREATE,
                StandardOpenOption.WRITE,
                StandardOpenOption.TRUNCATE_EXISTING)) {
            
            long bytesTransferred = sourceChannel.transferTo(0, sourceChannel.size(), destChannel);
            System.out.println("   Copied " + bytesTransferred + " bytes using transferTo()");
            
        } catch (IOException e) {
            System.err.println("Error copying file: " + e.getMessage());
        }
        
        // 4. ByteBuffer operations
        System.out.println("\n4. ByteBuffer operations:");
        ByteBuffer buffer = ByteBuffer.allocate(10);
        System.out.println("   Buffer capacity: " + buffer.capacity());
        System.out.println("   Buffer limit: " + buffer.limit());
        System.out.println("   Buffer position: " + buffer.position());
        
        // Write to buffer
        buffer.put((byte) 'H');
        buffer.put((byte) 'e');
        buffer.put((byte) 'l');
        buffer.put((byte) 'l');
        buffer.put((byte) 'o');
        System.out.println("   After writing 5 bytes, position: " + buffer.position());
        
        // Flip buffer for reading
        buffer.flip();
        System.out.println("   After flip(), limit: " + buffer.limit() + ", position: " + buffer.position());
        
        // Read from buffer
        System.out.print("   Reading from buffer: ");
        while (buffer.hasRemaining()) {
            System.out.print((char) buffer.get());
        }
        System.out.println();
        System.out.println("   After reading, position: " + buffer.position());
        
        // 5. Direct vs Non-direct buffers
        System.out.println("\n5. Direct vs Non-direct ByteBuffer:");
        ByteBuffer nonDirect = ByteBuffer.allocate(1024);
        ByteBuffer direct = ByteBuffer.allocateDirect(1024);
        
        System.out.println("   Non-direct buffer is direct: " + nonDirect.isDirect());
        System.out.println("   Direct buffer is direct: " + direct.isDirect());
        System.out.println("   Direct buffers may provide better performance for large I/O operations");
        
        // 6. File position and size
        System.out.println("\n6. File position and size:");
        try (FileChannel channel = FileChannel.open(
                Paths.get(fileName),
                StandardOpenOption.READ)) {
            
            System.out.println("   File size: " + channel.size() + " bytes");
            System.out.println("   Current position: " + channel.position());
            
            // Move to a specific position
            channel.position(10);
            System.out.println("   Position after moving to 10: " + channel.position());
            
            ByteBuffer smallBuffer = ByteBuffer.allocate(20);
            channel.read(smallBuffer);
            smallBuffer.flip();
            byte[] data = new byte[smallBuffer.remaining()];
            smallBuffer.get(data);
            System.out.println("   Content from position 10: " + new String(data));
            
        } catch (IOException e) {
            System.err.println("Error: " + e.getMessage());
        }
        
        // Cleanup
        System.out.println("\n7. Cleanup:");
        try {
            java.nio.file.Files.deleteIfExists(Paths.get(fileName));
            java.nio.file.Files.deleteIfExists(Paths.get(copyFileName));
            System.out.println("   Files deleted");
        } catch (IOException e) {
            System.err.println("Error deleting files: " + e.getMessage());
        }
    }
}

