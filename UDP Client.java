import java.io.*;   // Provides input/output classes
import java.net.*;  // Provides UDP networking classes

class UDPClient {

    public static void main(String[] args) throws Exception {

        // BufferedReader to read input from the user (keyboard)
        BufferedReader inFromUser =
                new BufferedReader(new InputStreamReader(System.in));

        // Create a DatagramSocket for the client
        DatagramSocket clientSocket = new DatagramSocket();

        // Get the IP address of the server (localhost means same machine)
        InetAddress IPAddress = InetAddress.getByName("localhost");

        // Byte arrays to store data to send and receive
        byte[] sendData = new byte[1024];
        byte[] receiveData = new byte[1024];

        // Prompt user to enter lowercase string
        System.out.println(
            "Enter the string in lowercase so that you receive the message in Uppercase from the server"
        );

        // Read the string from user
        String sentence = inFromUser.readLine();

        // Convert string to byte array for UDP transmission
        sendData = sentence.getBytes();

        // Create a UDP packet to send data to the server
        DatagramPacket sendPacket =
                new DatagramPacket(sendData, sendData.length, IPAddress, 9876);

        // Send the packet to the server
        clientSocket.send(sendPacket);

        // Create a packet to receive response from server
        DatagramPacket receivePacket =
                new DatagramPacket(receiveData, receiveData.length);

        // Receive response from server (waits until packet arrives)
        clientSocket.receive(receivePacket);

        // Convert received byte data into string
        String modifiedSentence = new String(receivePacket.getData());

        // Display message received from server
        System.out.println("FROM SERVER: " + modifiedSentence);

        // Close client socket
        clientSocket.close();
    }
}
