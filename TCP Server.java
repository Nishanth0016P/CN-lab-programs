/* SERVER program */

import java.net.*;   // Provides classes for networking (ServerSocket, Socket)
import java.io.*;    // Provides classes for input and output operations

public class TCPS {

    public static void main(String[] args) throws Exception {

        // Create a ServerSocket object that listens on port number 4000
        // This means the server is ready to accept client connections on this port
        ServerSocket sersock = new ServerSocket(4000);

        // Inform that the server has started and is waiting for a client
        System.out.println("Server ready for connection");

        // accept() waits until a client connects to the server
        // Once connected, it returns a Socket object for communication
        Socket sock = sersock.accept();

        // Connection between server and client is successfully established
        System.out.println("Connection Is successful and waiting for the client request");

        // Get input stream from the client (used to receive data from client)
        InputStream istream = sock.getInputStream();

        // Convert input stream into character stream and then into buffered reader
        // This allows reading text data line by line from the client
        BufferedReader fileRead = new BufferedReader(new InputStreamReader(istream));

        // Read the filename sent by the client
        String fname = fileRead.readLine();

        // Open the requested file from the server system
        // FileReader reads the file and BufferedReader helps read it line by line
        BufferedReader ContentRead = new BufferedReader(new FileReader(fname));

        // Get output stream to send data back to the client
        OutputStream ostream = sock.getOutputStream();

        // PrintWriter is used to send text data to the client
        // 'true' enables auto-flushing (data is sent immediately)
        PrintWriter pwrite = new PrintWriter(ostream, true);

        String str;

        // Read each line from the file and send it to the client
        while ((str = ContentRead.readLine()) != null) {
            pwrite.println(str);
        }

        // Close all opened resources and connections
        sock.close();          // Close client socket
        sersock.close();       // Close server socket
        pwrite.close();        // Close output writer
        fileRead.close();      // Close input reader from client
        ContentRead.close();   // Close file reader
    }
}
