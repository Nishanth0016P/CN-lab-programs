/* CLIENT program */

import java.net.*;   // Provides networking classes (Socket)
import java.io.*;    // Provides input and output classes

public class TCPC {

    public static void main(String[] args) throws Exception {

        // Create a socket and connect to the server
        // 127.0.0.1 is localhost (same machine)
        // 4000 is the port number on which the server is listening
        Socket sock = new Socket("127.0.0.1", 4000);

        // Ask the user to enter the filename to be requested from the server
        System.out.println("Enter the filename");

        // Read user input (filename) from the keyboard
        BufferedReader keyRead = new BufferedReader(new InputStreamReader(System.in));

        // Store the filename entered by the user
        String fname = keyRead.readLine();

        // Get output stream to send data to the server
        OutputStream ostream = sock.getOutputStream();

        // PrintWriter sends the filename to the server
        // 'true' enables auto-flush so data is sent immediately
        PrintWriter pwrite = new PrintWriter(ostream, true);

        // Send the filename to the server
        pwrite.println(fname);

        // Get input stream to receive data from the server
        InputStream istream = sock.getInputStream();

        // Convert input stream into buffered reader to read text line by line
        BufferedReader socketRead = new BufferedReader(new InputStreamReader(istream));

        String str;

        // Read the file content sent by the server and display it
        while ((str = socketRead.readLine()) != null) {
            System.out.println(str);
        }

        // Close all resources
        pwrite.close();       // Close output stream to server
        socketRead.close();   // Close input stream from server
        keyRead.close();      // Close keyboard input
    }
}
