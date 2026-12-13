# Java Socket Programming: Single-Threading vs Multithreading

## Overview

This project demonstrates TCP client-server communication in Java using Socket and ServerSocket.

It contains two implementations:

- **Single-Threading:** A server handles client connections sequentially.
- **Multithreading:** A server creates a separate thread to handle each connected client, allowing multiple clients to be handled concurrently.

## Project Structure

```text
multi-threading-server/
├── README.md
├── single-threading/
│   ├── Server.java
│   └── Client.java
└── multithreading/
    ├── Server.java
    └── Client.java
```

## Technologies Used

- Java
- TCP/IP
- Socket
- ServerSocket
- Java Threads
- Runnable
- Consumer

## Concepts Practiced

- Client-server architecture
- TCP socket communication
- Input and output streams
- BufferedReader and PrintWriter
- Thread creation and execution
- Concurrent client handling
- Resource management using try-with-resources
- Socket timeout

## How to Run

1. Open the project in your Java IDE.
2. Run the `Server` class first.
3. Run the corresponding `Client` class.
4. For the multithreading implementation, multiple clients can connect to the server concurrently.

## Learning Objective

The goal is to understand the difference between sequential client handling and concurrent client handling using Java multithreading.

## Future Improvements

- Replace thread-per-client with ExecutorService.
- Add proper exception handling.
- Implement graceful server shutdown.
- Test with more concurrent clients.
