package ejckv;

import java.util.Scanner;

public class KeyValidator {

    static final String ALPHABET = "ABCDEFGHJKLMNPQRSTUVWXYZ23456789";

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter key:");

        String key = scanner.nextLine();

        boolean valid = validate(key);

        if (valid) {
            System.out.println("VALID KEY");
        } else {
            System.out.println("INVALID KEY");
        }
    }

    static boolean validate(String key) {

        // Remove dashes
        key = key.replace("-", "");

        // Unscramble
        key = unscramble(key);

        // Split data
        String randomPart = key.substring(0, 12);
        String checksumPart = key.substring(12, 16);

        // Recalculate checksum
        int checksum = calculateChecksum(randomPart);

        // Encode expected checksum
        String expected = encodeChecksum(checksum);

        // Compare
        return expected.equals(checksumPart);
    }

    static String unscramble(String text) {

        char[] data = text.toCharArray();

        // Reverse swaps in reverse order
        swap(data, 7, 14);
        swap(data, 2, 10);
        swap(data, 1, 5);

        return new String(data);
    }

    static void swap(char[] data, int a, int b) {

        char temp = data[a];
        data[a] = data[b];
        data[b] = temp;
    }

    static int calculateChecksum(String text) {

        int sum = 0;

        for (char c : text.toCharArray()) {
            sum += c;
        }

        return sum % 1024;
    }

    static String encodeChecksum(int value) {

        char[] out = new char[4];

        for (int i = 0; i < 4; i++) {
            out[i] = ALPHABET.charAt(value % ALPHABET.length());
            value /= ALPHABET.length();
        }

        return new String(out);
    }
}
