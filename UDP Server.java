import java.net.*;  // Provides UDP networking classes

class UDPServer {

    public static void main(String args[]) throws Exception {

        // Create a DatagramSocket on port 9876
        // This socket is used to receive and send UDP packets
        DatagramSocket serverSocket = new DatagramSocket(9876);

        // Message indicating that server is ready
        System.out.println("Server is Ready for the client");

        // Byte arrays to store received and sent data
        byte[] receiveData = new byte[1024];
        byte[] sendData = new byte[1024];

        // Server runs continuously to handle multiple client requests
        while (true) {

            // DatagramPacket object to receive data from client
            DatagramPacket receivePacket =
                    new DatagramPacket(receiveData, receiveData.length);

            // Receive packet from client (program waits here until data arrives)
            serverSocket.receive(receivePacket);

            // Convert received byte data into string
            String sentence = new String(receivePacket.getData());

            // Display received message
            System.out.println("RECEIVED: " + sentence);

            // Get client's IP address from received packet
            InetAddress IPAddress = receivePacket.getAddress();

            // Get client's port number
            int port = receivePacket.getPort();

            // Convert received string to uppercase
            String capitalizedSentence = sentence.toUpperCase();

            // Convert uppercase string back to byte format
            sendData = capitalizedSentence.getBytes();

            // Create a packet to send data back to the client
            DatagramPacket sendPacket =
                    new DatagramPacket(sendData, sendData.length, IPAddress, port);

            // Send the packet to the client
            serverSocket.send(sendPacket);
        }
    }
}
