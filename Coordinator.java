import java.io.IOException;
import java.net.*;
public class Coordinator {
    public static void main(String[] args) throws IOException {

    // Create a server socket that listens on port 5000.
      ServerSocket server = new ServerSocket(5001);
      System.out.println("Coordinator waiting for workers...");

      // We wait for a worker to connect.
      // Until a worker connects or an error happens, this will be blocked.
      Socket worker = server.accept();
      System.out.println("Worker connected successfully...");
    }
}