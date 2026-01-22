/* RSA Algorithm - Single Function Version */

import java.math.BigInteger;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import java.util.Scanner;

public class RSA {

    public static void main(String[] args) {

        // Scanner to take input from user
        Scanner sc = new Scanner(System.in);

        // Random object for generating prime numbers
        Random random = new Random();

        // Bit length for prime number generation
        int bitLength = 1024;

        /*
         * STEP 1: Generate two large prime numbers p and q
         */
        BigInteger p = BigInteger.probablePrime(bitLength, random);
        BigInteger q = BigInteger.probablePrime(bitLength, random);

        System.out.println("Prime number p: " + p);
        System.out.println("Prime number q: " + q);

        /*
         * STEP 2: Calculate modulus N = p * q
         */
        BigInteger N = p.multiply(q);

        /*
         * STEP 3: Calculate phi = (p - 1)(q - 1)
         */
        BigInteger phi = p.subtract(BigInteger.ONE)
                          .multiply(q.subtract(BigInteger.ONE));

        /*
         * STEP 4: Choose public key e such that gcd(e, phi) = 1
         */
        BigInteger e = BigInteger.probablePrime(bitLength / 2, random);

        while (!e.gcd(phi).equals(BigInteger.ONE)) {
            e = e.add(BigInteger.ONE);
        }

        System.out.println("Public Key (e): " + e);

        /*
         * STEP 5: Calculate private key d
         * d is modular inverse of e mod phi
         */
        BigInteger d = e.modInverse(phi);

        System.out.println("Private Key (d): " + d);
        System.out.println("Modulus (N): " + N);

        /*
         * STEP 6: Take plaintext input from user
         */
        System.out.println("\nEnter the plain text:");
        String plainText = sc.nextLine();

        // Convert plaintext to byte array
        byte[] plainBytes = plainText.getBytes(StandardCharsets.UTF_8);

        /*
         * STEP 7: Encryption
         * Cipher = message^e mod N
         */
        BigInteger encrypted =
                new BigInteger(plainBytes).modPow(e, N);

        System.out.println("\nEncrypted Data:");
        System.out.println(encrypted);

        /*
         * STEP 8: Decryption
         * Message = cipher^d mod N
         */
        BigInteger decrypted =
                encrypted.modPow(d, N);

        String decryptedText =
                new String(decrypted.toByteArray(), StandardCharsets.UTF_8);

        System.out.println("\nDecrypted Text:");
        System.out.println(decryptedText);

        // Close scanner
        sc.close();
    }
}
