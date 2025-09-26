
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class Server{

    public void run(){
        int port = 8080;
        try {
            ServerSocket socket=new ServerSocket(port);
            
            //socket.setSoTimeout(10000);
            while(true){
                System.out.println("Server started on port: " + port);
                Socket acceptedConnection=socket.accept();
                System.out.println("Connection accepted from client:"+ acceptedConnection.getRemoteSocketAddress());
                // Handle the accepted connection (e.g., create a new thread to manage client communication)
                
                PrintWriter toClient=new PrintWriter(acceptedConnection.getOutputStream(), true);
                BufferedReader fromClient=new BufferedReader(new InputStreamReader(acceptedConnection.getInputStream()));
                toClient.println("Hello from server");
                toClient.close();
                fromClient.close();
                acceptedConnection.close();
            
            }

        } catch (IOException e) {
            System.out.println("Error starting server: " + e.getMessage());
            e.printStackTrace();
        }
    }
    public static void main(String[] args) {
        Server server=new Server();
        try {
            server.run();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}