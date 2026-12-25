import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.*;
public class Coordinator {
    public static void main(String[] args) throws IOException {

    // Create a server socket that listens on port 5001.
      ServerSocket server = new ServerSocket(5001);
      System.out.println("Coordinator waiting for workers...");

      // We wait for a worker to connect.
      // Until a worker connects or an error happens, this will be blocked.
      Socket worker = server.accept();
      System.out.println("Worker connected successfully...");

      // Obtain the output stream for sending data to the worker.
OutputStream out = worker.getOutputStream();

    // Send a message to the connected worker.
    out.write("Hello Worker!".getBytes());

   // Get the input stream to receive data from the worker.
     InputStream in = worker.getInputStream();

     // Read the worker's 18-byte response.
     byte[] data = in.readNBytes(18);

     // Convert the bytes into text and display the response.
     System.out.println(new String(data));
    }
}