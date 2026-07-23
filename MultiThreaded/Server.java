import java.io.IOException;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.function.Consumer;

public class Server {
    public Consumer<Socket> getConsumer() {
        return (clientSocket) -> {
            try (PrintWriter toClient = new PrintWriter(clientSocket.getOutputStream(), true)) {
                System.out.println("Server is connected with port " + clientSocket.getRemoteSocketAddress());
                toClient.println("Hello from server " + clientSocket.getInetAddress());
            } catch (IOException ex) {
                ex.printStackTrace();
            }
        };

        // return new Consumer<Socket>() {
        //     @Override
        //     public void accept(Socket clientSocket) {
        //         try (PrintWriter toClient = new PrintWriter(clientSocket.getOutputStream(), true)) {
        //             System.out.println("Server is connected with port " + clientSocket.getRemoteSocketAddress());
        //             toClient.println("Hello from server " + clientSocket.getInetAddress());
        //         } catch (IOException ex) {
        //             ex.printStackTrace();
        //         }
        //     }
        // };
    }

    public static void main(String[] args) {
        System.out.println("Starting server...");
        Server server = new Server();
        int port = 8010;
        
        try(ServerSocket serverSocket = new ServerSocket(port)) {
            serverSocket.setSoTimeout(10000);

            while(true) {
                System.out.println("Server is listening on port " + port + "...");
                Socket connectedSocket = serverSocket.accept();
                Thread thread = new Thread(() -> server.getConsumer().accept(connectedSocket));
                thread.start();
            }
            
        }catch(IOException ex) {
            ex.printStackTrace();
        }
    }
}