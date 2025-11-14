# Multithreading in Java - Complete Guide

## What is Multithreading?

Multithreading is a Java feature that allows concurrent execution of two or more parts of a program for maximum utilization of CPU. Each part of such a program is called a **thread**, and each thread defines a separate path of execution.

## Key Concepts

### 1. **Thread vs Process**
- **Process**: An independent program with its own memory space
- **Thread**: A lightweight sub-process that shares memory space with other threads in the same process

### 2. **Thread Types in Java**

#### **User Threads (Non-Daemon Threads)**
- Default thread type
- JVM waits for all user threads to complete before terminating
- Created by default when you create a new thread

#### **Daemon Threads**
- Background threads that provide services to user threads
- JVM doesn't wait for daemon threads to complete
- Automatically terminated when all user threads finish
- Examples: Garbage collector, finalizer thread

### 3. **Thread Creation Methods**

1. **Extending Thread class**
2. **Implementing Runnable interface**
3. **Using ExecutorService (Recommended)**
4. **Using Callable and Future**

### 4. **Thread Lifecycle States**

- **NEW**: Thread created but not started
- **RUNNABLE**: Thread is executing
- **BLOCKED**: Thread waiting for monitor lock
- **WAITING**: Thread waiting indefinitely
- **TIMED_WAITING**: Thread waiting for specified time
- **TERMINATED**: Thread has completed execution

## Examples in This Project

1. **BasicThreadExample.java** - Basic thread creation
2. **UserVsDaemonThread.java** - User vs Daemon threads
3. **ThreadLifecycle.java** - Thread states demonstration
4. **SynchronizationExample.java** - Thread synchronization
5. **ThreadPoolExample.java** - ExecutorService and thread pools
6. **CallableFutureExample.java** - Callable and Future
7. **ProducerConsumerExample.java** - Classic producer-consumer problem

## Running Examples

Compile and run any example:
```bash
javac *.java
java ExampleName
```

