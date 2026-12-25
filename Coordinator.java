import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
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

     // Create a writer to send text messages to the worker.
     PrintWriter out = new PrintWriter(worker.getOutputStream(), true);

    // Send a text message followed by a newline.
     out.println("We are building a distributed computing engine from scratch.");

   // Create a reader to receive text messages from the worker.
     BufferedReader in = new BufferedReader(
      new InputStreamReader(worker.getInputStream()));

    // Read the worker's response until a line ending is encountered.
     String message = in.readLine();

     // Display the received response.
    System.out.println(message);
    }
}