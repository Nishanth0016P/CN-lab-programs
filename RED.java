import java.util.Random;
import java.util.Scanner;

public class RedCongestionControl {

    public static void main(String[] args) {

        // Scanner is used to take input from the user
        Scanner scanner = new Scanner(System.in);

        // Maximum number of packets to be sent
        System.out.println("Enter the maximum number of packets:");
        int maxPackets = scanner.nextInt();

        // Maximum number of packets the queue can hold
        System.out.println("Enter the queue size:");
        int queueSize = scanner.nextInt();

        // Maximum probability of dropping a packet
        System.out.println("Enter the maximum probability:");
        double maxProbability = scanner.nextDouble();

        // Minimum probability of dropping a packet
        System.out.println("Enter the minimum probability:");
        double minProbability = scanner.nextDouble();

        // Threshold after which congestion control starts
        System.out.println("Enter the threshold value:");
        int threshold = scanner.nextInt();

        // Random object to generate random numbers
        // System.currentTimeMillis() ensures different randomness every run
        Random rand = new Random(System.currentTimeMillis());

        // Current number of packets in the queue
        int queueLength = 0;

        // Loop for sending packets one by one
        for (int i = 0; i < maxPackets; i++) {

            // Drop probability calculation using RED formula
            // slope = (maxP - minP) / (queueSize - threshold)
            double slope = (maxProbability - minProbability) / (queueSize - threshold);

            // dropProbability increases as queue length increases
            double dropProbability =
                    minProbability + slope * (queueLength - threshold);

            /*
             * Condition to drop packet:
             * 1. Queue length has crossed the threshold
             * 2. A random number is less than drop probability
             */
            if (queueLength >= threshold && rand.nextDouble() < dropProbability) {

                System.out.println("Packet dropped (CONGESTION AVOIDANCE)");

            } else {

                // Packet is accepted into the queue
                System.out.println("Packet accepted " + (i + 1));
                queueLength++;
            }
        }

        // Closing the scanner to free resources
        scanner.close();
    }
}
