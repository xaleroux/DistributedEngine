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
         // Read the coordinator's message without specifying its length.
         String message = in.readLine();

           // Display the message received from the coordinator.
           System.out.println(message);

           // Create a writer to send text messages to the coordinator.
           PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

           // Send a response to the coordinator followed by a newline.
           out.println("Worker received the instruction successfully.");
    }
}