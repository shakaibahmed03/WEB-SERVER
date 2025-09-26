# Multi-threaded Socket Server with Thread Pool (Java)

This project demonstrates a simple **multi-threaded server** in Java that handles multiple client connections concurrently using a **thread pool** (`ExecutorService`).

---

##  Features
- Listens for incoming client connections on **port 8080**.
- Handles multiple clients simultaneously using a fixed-size thread pool.
- Sends a greeting message back to each connected client.
- Uses **lambda expressions** to simplify `Runnable` implementation.

---

##  How It Works
1. The server creates a `ServerSocket` and listens on port 8080.
2. For each client connection:
   - A `Socket` is accepted.
   - The task is submitted to the thread pool.
   - The client receives a message:  
     ```
     Hello from server <client-ip>
     ```
3. The thread pool ensures that only a fixed number of threads run concurrently. Extra client requests wait in a queue until a thread becomes available.

---

##  Architecture Diagram
    ┌────────────────────────┐
    │      Client 1          │
    └──────────┬─────────────┘
               │
    ┌──────────▼──────────┐
    │      Client 2       │
    └──────────┬──────────┘
               │
    ┌──────────▼──────────┐
    │      Client N       │
    └──────────┬──────────┘
               │
      ┌────────▼────────┐
      │  ServerSocket   │  (listens on port 8080)
      └────────┬────────┘
               │ accepts connections
               ▼
    ┌─────────────────────────────┐
    │     Thread Pool (Executor)  │
    │ ┌────────┬────────┬───────┐ │
    │ │Thread 1│Thread 2│ ...   │ │
    │ └────────┴────────┴───────┘ │
    └─────────────────────────────┘
               │
    ┌──────────▼───────────┐
    │   handleClient()     │
    │  sends "Hello ..."   │
    └──────────────────────┘

---

## 📂 Project Structure
    Server.java # Multi-threaded server with thread pool
    Client.java # Simple client for testing

---

## ▶️ Running the Project
1. Compile the server:
   ```bash
   javac Server.java

2. Run the server: 
```bash
   java Server

(Do the same for client on another terminal)


