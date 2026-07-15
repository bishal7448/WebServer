import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class Server {
    public void run() throws IOException {
        System.out.println("Starting server...");
        int port = 8010;
        ServerSocket serverSocket = new ServerSocket(port);
        serverSocket.setSoTimeout(10000);

        while(true) {
            try{
                System.out.println("Server is listening on port " + port + "...");
                Socket acceptedSocket = serverSocket.accept();
                System.out.println("Connection is accepted from client " + acceptedSocket.getRemoteSocketAddress());
                PrintWriter toClient = new PrintWriter(acceptedSocket.getOutputStream());
                BufferedReader fromClient = new BufferedReader(new InputStreamReader(acceptedSocket.getInputStream()));
                toClient.println("Hello from server.");             
                String rsp = fromClient.readLine();
                System.out.println("Response from client: " + rsp);
                toClient.close();
                fromClient.close();
                acceptedSocket.close();  
            }catch(IOException ex) {
                ex.printStackTrace();
            }  
        }
    }

    public static void main(String[] args) {
        Server server = new Server();
        try{
            server.run();
        }catch(IOException ex) {
            ex.printStackTrace();
        }
    }
}