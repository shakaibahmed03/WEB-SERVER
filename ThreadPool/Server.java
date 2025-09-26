import java.io.IOException;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Server {
    private final ExecutorService threadPool;

    public Server(int poolsize) {
        this.threadPool = Executors.newFixedThreadPool(poolsize);
    }

    public void handleClient(Socket clientSocket) {
        
        try (PrintWriter toSocket = new PrintWriter(clientSocket.getOutputStream(), true)) {
            toSocket.println("Hello from server " + clientSocket.getInetAddress());
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }

    public static void main(String[] args) {
        int port = 8080;
        int poolsize = 10; 
        Server server = new Server(poolsize);

        try {
            ServerSocket serverSocket = new ServerSocket(port);
            System.out.println("Server is listening on port " + port);

            while (true) {
                Socket clientSocket = serverSocket.accept();

                
                server.threadPool.execute(() -> server.handleClient(clientSocket));
                //server.threadPool.execute(new Runnable() {
                //@Override
                //public void run() {
                //server.handleClient(clientSocket);
                //}
            }
        } catch (IOException ex) {
            ex.printStackTrace();
        } finally {
        
            server.threadPool.shutdown();
        }
    }
}