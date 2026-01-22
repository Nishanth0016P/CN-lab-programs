import java.util.Scanner;

public class CRC {

    public static void main(String args[]) {

        // Scanner to read input from user
        Scanner sc = new Scanner(System.in);

        /* =======================
           SENDER SIDE
           ======================= */
        System.out.println("At Sender Side:");

        // Read original message bits
        System.out.print("Enter message bits: ");
        String message = sc.nextLine();

        // Read generator polynomial
        System.out.print("Enter generator: ");
        String generator = sc.nextLine();

        // Data array = message bits + (generator length - 1)
        int data[] = new int[message.length() + generator.length() - 1];

        // Divisor array stores generator bits
        int divisor[] = new int[generator.length()];

        // Convert message bits from String to int array
        for (int i = 0; i < message.length(); i++) {
            data[i] = message.charAt(i) - '0';
        }

        // Convert generator bits from String to int array
        for (int i = 0; i < generator.length(); i++) {
            divisor[i] = generator.charAt(i) - '0';
        }

        /*
         * CRC calculation using XOR division
         */
        for (int i = 0; i < message.length(); i++) {
            if (data[i] == 1) {
                for (int j = 0; j < divisor.length; j++) {
                    data[i + j] ^= divisor[j]; // XOR operation
                }
            }
        }

        // Append original message bits back to data
        for (int i = 0; i < message.length(); i++) {
            data[i] = message.charAt(i) - '0';
        }

        // Display transmitted code (message + CRC)
        System.out.print("The checksum code is: ");
        for (int bit : data) {
            System.out.print(bit);
        }
        System.out.println();

        /* =======================
           RECEIVER SIDE
           ======================= */
        System.out.println("\nAt Receiver Side:");

        // Read received message
        System.out.print("Enter checksum code: ");
        message = sc.nextLine();

        // Read generator again
        System.out.print("Enter generator: ");
        generator = sc.nextLine();

        data = new int[message.length() + generator.length() - 1];
        divisor = new int[generator.length()];

        // Convert received message to int array
        for (int i = 0; i < message.length(); i++) {
            data[i] = message.charAt(i) - '0';
        }

        // Convert generator to int array
        for (int i = 0; i < generator.length(); i++) {
            divisor[i] = generator.charAt(i) - '0';
        }

        /*
         * Recalculate remainder at receiver
         */
        for (int i = 0; i < message.length(); i++) {
            if (data[i] == 1) {
                for (int j = 0; j < divisor.length; j++) {
                    data[i + j] ^= divisor[j];
                }
            }
        }

        /*
         * Check if remainder is all zeros
         */
        boolean valid = true;
        for (int bit : data) {
            if (bit == 1) {
                valid = false;
                break;
            }
        }

        // Display result
        if (valid)
            System.out.println("Data stream is valid");
        else
            System.out.println("Data stream is invalid. CRC error occurred.");

        sc.close();
    }
}
