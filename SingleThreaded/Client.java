import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.InetAddress;
import java.net.Socket;
import java.net.UnknownHostException;

public class Client {
    public void run() throws UnknownHostException, IOException {
        int port = 8010;
        InetAddress address = InetAddress.getByName("localhost");
        Socket clientSocket = new Socket(address, port);
        PrintWriter toServer = new PrintWriter(clientSocket.getOutputStream());
        BufferedReader fromServer = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
        toServer.println("Hello from client.");        
        String rsp = fromServer.readLine();        
        System.out.println("response from server: " + rsp);
        toServer.close();
        fromServer.close();
        clientSocket.close();
    }

    public static void main(String[] args) {
        Client client = new Client();
        try{
            client.run();
        }catch(IOException ex) {
            ex.printStackTrace();
        }
    }
}
