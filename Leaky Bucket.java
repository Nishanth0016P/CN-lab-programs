import java.util.Scanner;

public class Main {

    public static void main(String args[]) {

        // Scanner is used to read input from the keyboard
        Scanner in = new Scanner(System.in);

        // bucket_remaining stores how many packets are currently in the bucket
        int bucket_remaining = 0;

        // sent -> packets sent out in this time unit
        // received -> packets accepted or dropped
        int sent, received;

        // Taking bucket capacity from user
        System.out.println("Enter the bucket capacity");
        int bucket_capacity = in.nextInt();

        // Taking bucket rate (how many packets can be sent per time unit)
        System.out.println("Enter the bucket rate (Rate at which the bucket sends the packets)");
        int bucket_rate = in.nextInt();

        // Number of packets to be sent
        System.out.println("Enter the number of packets to be sent");
        int n = in.nextInt();

        // Buffer array to store packet sizes
        int[] buf = new int[30];

        // Reading packet sizes
        System.out.println("Enter the packets sizes one by one");
        for (int i = 0; i < n; i++) {
            buf[i] = in.nextInt();
        }

        // Printing table header
        System.out.println(String.format(
                "%s\t\t%s\t\t%s\t%s\t%s",
                "Time_t", "P_size", "accepted", "sent", "remaining"));

        // Loop represents each time unit
        for (int i = 0; i < n; i++) {

            /*
             * Step 1: Check whether the incoming packet can be accepted
             */
            if (buf[i] != 0) {

                // If adding packet exceeds bucket capacity → drop it
                if (bucket_remaining + buf[i] > bucket_capacity) {
                    received = -1; // -1 indicates packet dropped
                } else {
                    received = buf[i];             // packet accepted
                    bucket_remaining += buf[i];    // add to bucket
                }

            } else {
                received = 0; // no packet arrived
            }

            /*
             * Step 2: Send packets from bucket at fixed rate
             */
            if (bucket_remaining != 0) {

                // If bucket has fewer packets than rate
                if (bucket_remaining < bucket_rate) {
                    sent = bucket_remaining;
                    bucket_remaining = 0;
                }
                // If bucket has more packets than rate
                else {
                    sent = bucket_rate;
                    bucket_remaining = bucket_remaining - bucket_rate;
                }

            } else {
                sent = 0; // nothing to send
            }

            /*
             * Step 3: Print result for this time unit
             */
            if (received == -1) {
                // Packet was dropped
                System.out.println(String.format(
                        "%d\t\t%d\t\tdropped\t\t%d\t\t%d",
                        i + 1, buf[i], sent, bucket_remaining));
            } else {
                // Packet was accepted
                System.out.println(String.format(
                        "%d\t\t%d\t\t%d\t\t%d\t\t%d",
                        i + 1, buf[i], received, sent, bucket_remaining));
            }
        }

        // Close scanner to free memory
        in.close();
    }
}
