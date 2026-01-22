import java.util.Scanner;

public class TokenBucket {

    public static void main(String args[]) {

        // Scanner to take input from user
        Scanner sc = new Scanner(System.in);

        // tokens -> number of tokens currently in the bucket
        int tokens = 0;

        // req -> tokens requested in one cycle
        // sent -> tokens actually added to bucket
        int req, sent;

        // Maximum number of tokens the bucket can hold
        System.out.println("Enter the bucket capacity");
        int cap = sc.nextInt();

        // Rate at which tokens are generated per cycle
        System.out.println("Enter the token generation rate");
        int rate = sc.nextInt();

        // Number of cycles
        System.out.println("Enter number of cycles");
        int n = sc.nextInt();

        // Table heading
        System.out.println(String.format(
                "%s\t%s\t%s\t%s",
                "Time", "Requested", "Sent", "Remaining"));

        // Each loop represents one time cycle
        for (int i = 0; i < n; i++) {

            // Tokens requested in each cycle is equal to generation rate
            req = rate;

            /*
             * Check if bucket overflows when new tokens are added
             */
            if (tokens + req > cap) {

                // Only add tokens until bucket becomes full
                sent = cap - tokens;
                tokens = cap;

            } else {

                // All requested tokens are added
                sent = req;
                tokens += req;
            }

            // Print status for this cycle
            System.out.println(String.format(
                    "%d\t%d\t\t%d\t\t%d",
                    i + 1, req, sent, tokens));
        }

        // Close scanner
        sc.close();
    }
}
