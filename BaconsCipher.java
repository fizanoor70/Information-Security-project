package CipherProject;

import java.util.Scanner;
import java.util.*;

public class BaconsCipher {

    // 5-bit patterns for A–Z (A=AAAAA, B=AAAAB, …, Z=BBAAB)
    private static final String[] BINARY_CODES = {
        "AAAAA", // A
        "AAAAB", // B
        "AAABA", // C
        "AAABB", // D
        "AABAA",//E
        "AABAB", // F
        "AABBA", // G
        "AABBB", // H
        "ABAAA", // I
        "ABAAB",//J
        "ABABA", // K
        "ABABB", // L
        "ABBAA", // M
        "ABBAB", // N
        "ABBBA", // O
        "ABBBB", // P
        "BAAAA", // Q
        "BAAAB", // R
        "BAABA", // S
        "BAABB", // T
        "BABAA", // U
        "BABAB", // V
        "BABBA", // W
        "BABBB", // X
        "BBAAA", // Y
        "BBAAB"  // Z
    };

    // Map from 5-bit code to letter
    private static final Map<String, Character> CODE_MAP = new HashMap<>();
    static {
        for (int i = 0; i < BINARY_CODES.length; i++) {
            CODE_MAP.put(BINARY_CODES[i], (char) ('A' + i));
        }
    }

    /**
     * Encodes a plaintext string into Baconian cipher.
     * Non-alphabetic characters are preserved as-is.
     */
    public static String encode(String plain) {
        StringBuilder sb = new StringBuilder();
        for (char c : plain.toUpperCase().toCharArray()) {
            if (c >= 'A' && c <= 'Z') {
                sb.append(BINARY_CODES[c - 'A']);
            } else {
                sb.append(c);
            }
        }
        return sb.toString();
    }

    /**
     * Decodes a Baconian cipher string back to plaintext.
     */
    public static String decode(String cipher) {
        StringBuilder sb = new StringBuilder();

        cipher = cipher.replace(" ", "");

        int i = 0;
        while (i < cipher.length()) {
            char c = cipher.charAt(i);
            if (c == 'A' || c == 'B') {
                if (i + 5 <= cipher.length()) {
                    String code = cipher.substring(i, i + 5);
                    sb.append(CODE_MAP.getOrDefault(code, '?'));
                    i += 5;
                } else {
                    sb.append('?');
                    break;
                }
            } else {
                sb.append(c);
                i++;
            }
        }
        return sb.toString();
    }


public static void main(String[] args) {

    Scanner sc = new Scanner(System.in);

    while (true) {

        System.out.println("\n===== BACON'S CIPHER =====");
        System.out.println("1. Encryption");
        System.out.println("2. Decryption");
        System.out.println("3. Exit");

        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();
        sc.nextLine();

if (choice == 1) {

    System.out.print("Enter your message: ");
    String message = sc.nextLine();

    String result = encode(message);
    System.out.println("Encrypted Text: " + result);

    System.out.print("Do you want to decrypt this text? (yes/no): ");
    String answer = sc.nextLine();

    if (answer.equalsIgnoreCase("yes")) {

        String decrypted = decode(result);
        System.out.println("Decrypted Text: " + decrypted);

    }

}
else if (choice == 2) {

    System.out.print("Enter your cipher text: ");
    String message = sc.nextLine();

    String result = decode(message);
    System.out.println("Decrypted Text: " + result);

    System.out.print("Do you want to encrypt this text again? (yes/no): ");
    String answer = sc.nextLine();

    if (answer.equalsIgnoreCase("yes")) {

        String encrypted = encode(result);
        System.out.println("Encrypted Text: " + encrypted);

    }

}
else if (choice == 3) {

    System.out.println("Thank you for using Bacon's Cipher!");
    break;

}

        else {

            System.out.println("Invalid Choice! Please try again.");

        }
    }

    sc.close();
}
}