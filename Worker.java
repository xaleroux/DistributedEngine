import java.net.*;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;

public class Worker {
    public static void main(String[] args) throws IOException {

        // Connect to the coordinator on port 5001.
        Socket socket = new Socket("localhost", 5001);

        System.out.println("Connected to coordinator");
        // Create a reader to receive text messages from the coordinator.
        BufferedReader in = new BufferedReader(
       new InputStreamReader(socket.getInputStream()));

           // Create a writer to send text messages to the coordinator.
           PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

          // Declare a variable to store incoming messages.
          String message;

           // Receive and respond to each incoming message.
          while ((message = in.readLine()) != null) {
          System.out.println(message);

            //Acknowledge each received instruction.
           out.println("Worker received the instruction successfully.");
          }
    }
}