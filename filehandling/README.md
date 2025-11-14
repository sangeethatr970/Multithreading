# File Handling in Java

## Overview

Java provides two main packages for file handling:
1. **java.io** - Traditional I/O (Input/Output) package
2. **java.nio** - New I/O package (introduced in Java 7)

## java.io Package

The `java.io` package provides classes for:
- **Character Streams**: For text data (Reader/Writer classes)
- **Byte Streams**: For binary data (InputStream/OutputStream classes)
- **Buffered Streams**: For efficient I/O operations

### Key Classes:
- `File` - Represents file and directory pathnames
- `FileReader` / `FileWriter` - Character-based file I/O
- `BufferedReader` / `BufferedWriter` - Buffered character streams
- `FileInputStream` / `FileOutputStream` - Byte-based file I/O
- `BufferedInputStream` / `BufferedOutputStream` - Buffered byte streams

## java.nio Package

The `java.nio` (New I/O) package provides:
- **Non-blocking I/O**: Asynchronous operations
- **Channels and Buffers**: More efficient data transfer
- **Path API**: Modern file path handling
- **Files Utility**: High-level file operations

### Key Classes:
- `Path` - Represents a file system path
- `Paths` - Factory for creating Path objects
- `Files` - Utility class for file operations
- `FileChannel` - Channel for reading/writing files
- `ByteBuffer` - Buffer for byte data

## Differences: java.io vs java.nio

| Feature | java.io | java.nio |
|---------|---------|----------|
| **I/O Model** | Stream-based | Buffer and Channel-based |
| **Blocking** | Blocking I/O | Non-blocking I/O support |
| **Performance** | Good for small files | Better for large files |
| **API Style** | Older, verbose | Modern, concise |
| **Path Handling** | File class | Path interface |

## Examples in This Package

1. **BasicFileIOExample.java** - Basic file operations with java.io
2. **CharacterStreamExample.java** - Reading/writing text files
3. **ByteStreamExample.java** - Reading/writing binary files
4. **BufferedIOExample.java** - Using buffered streams
5. **NIOFileExample.java** - Modern file operations with java.nio
6. **NIOChannelExample.java** - Using channels and buffers
7. **FileComparisonExample.java** - Comparing io vs nio performance

## Running Examples

Compile and run from the parent directory:
```bash
javac filehandling/*.java
java filehandling.ExampleName
```

