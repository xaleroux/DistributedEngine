import java.net.*;
import java.io.IOException;

public class Worker {
    public static void main(String[] args) throws IOException {

        // Connect to the coordinator on port 5000.
        Socket socket = new Socket("localhost", 5001);

        System.out.println("Connected to coordinator");
    }
}