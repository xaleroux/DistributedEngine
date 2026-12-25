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

        // Wait until a worker connects.
        Socket worker = server.accept();
        System.out.println("Worker connected successfully...");

        // Create a writer to send text messages to the worker.
        PrintWriter out = new PrintWriter(worker.getOutputStream(), true);

        // Create a reader to receive text messages from the worker.
        BufferedReader in = new BufferedReader(
            new InputStreamReader(worker.getInputStream())
        );

        // Send and receive a message five times.
        for (int i = 1; i <= 5; i++) {

            // Send an instruction to the worker.
            out.println("Instruction " + i);

            // Receive and display the worker's response.
            String message = in.readLine();
            System.out.println(message);
        }

        // Close the connection and server socket.
        worker.close();
        server.close();
    }
}