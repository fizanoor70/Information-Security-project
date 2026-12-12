package CipherProject;

import java.util.Scanner;

public class AffineCipher {

    static int a, b;

    // Encryption: E(x) = (a*x + b) mod 26
    static String encrypt(String msg) {
        String cipher = "";
        for (char ch : msg.toCharArray()) {
            if (Character.isLetter(ch)) {
                int x = ch - 'A';
                cipher += (char) ((a * x + b) % 26 + 'A');
            } else {
                cipher += ch;
            }
        }
        return cipher;
    }

    // Decryption: D(y) = a_inv * (y - b) mod 26
    static String decrypt(String cipher) {
        int aInv = 0;
        for (int i = 0; i < 26; i++) {
            if ((a * i) % 26 == 1) {
                aInv = i;
            }
        }

        String msg = "";
        for (char ch : cipher.toCharArray()) {
            if (Character.isLetter(ch)) {
                int y = ch - 'A';
                msg += (char) ((aInv * (y - b + 26)) % 26 + 'A');
            } else {
                msg += ch;
            }
        }
        return msg;
    }

    static int gcd(int x, int y) {
        return y == 0 ? x : gcd(y, x % y);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== AFFINE CIPHER =====");
            System.out.println("1. Encrypt");
            System.out.println("2. Decrypt");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1 || choice == 2) {
                System.out.print("Enter message: ");
                String text = sc.nextLine().toUpperCase();

                System.out.print("Enter key a: ");
                a = sc.nextInt();
                System.out.print("Enter key b: ");
                b = sc.nextInt() % 26;
                sc.nextLine();

                if (gcd(a, 26) != 1) {
                    System.out.println("Invalid 'a'! It must be coprime with 26.");
                    System.out.println("Valid values: 1, 3, 5, 7, 9, 11, 15, 17, 19, 21, 23, 25");
                    continue;
                }

                if (choice == 1) {
                    String encrypted = encrypt(text);
                    System.out.println("Encrypted Message: " + encrypted);

                    System.out.print("Do you want to decrypt it? (y/n): ");
                    String ans = sc.nextLine();
                    if (ans.equalsIgnoreCase("y")) {
                        System.out.println("Decrypted Message: " + decrypt(encrypted));
                    }
                } else {
                    String decrypted = decrypt(text);
                    System.out.println("Decrypted Message: " + decrypted);

                    System.out.print("Do you want to encrypt it? (y/n): ");
                    String ans = sc.nextLine();
                    if (ans.equalsIgnoreCase("y")) {
                        System.out.println("Encrypted Message: " + encrypt(decrypted));
                    }
                }
            } else if (choice != 3) {
                System.out.println("Invalid choice!");
            }

        } while (choice != 3);

        System.out.println("Program ended.");
        sc.close();
    }
}