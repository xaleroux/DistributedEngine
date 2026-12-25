import java.net.*;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

public class Worker {
    public static void main(String[] args) throws IOException {

        // Connect to the coordinator on port 5001.
        Socket socket = new Socket("localhost", 5001);

        System.out.println("Connected to coordinator");
        // Obtain the input stream for receiving data from the coordinator.
         InputStream in = socket.getInputStream();
         // Read the 13 bytes of the expected message.
          byte[] data = in.readNBytes(13);
          // Convert the received bytes into readable text.
           String message = new String(data);

           // Display the message received from the coordinator.
           System.out.println(message);

           // Get the output stream to send data back to the coordinator.
            OutputStream out = socket.getOutputStream();

            // Send a response back to the coordinator.
             out.write("Hello Coordinator!".getBytes());
    }
}