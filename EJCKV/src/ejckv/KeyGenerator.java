package ejckv;

import java.util.Random;

public class KeyGenerator {

    static final String ALPHABET = "ABCDEFGHJKLMNPQRSTUVWXYZ23456789";

    static Random random = new Random();

    public static void main(String[] args) {

        // Generate 12 random characters
        String randomPart = generateRandomText(12);

        // Calculate checksum
        int checksum = calculateChecksum(randomPart);

        // Encode checksum into 4 characters
        String checksumText = encodeChecksum(checksum);

        // Combine
        String fullKey = randomPart + checksumText;

        // Scramble key
        fullKey = scramble(fullKey);

        // Format with dashes
        fullKey = formatKey(fullKey);

        System.out.println("Generated Key:");
        System.out.println(fullKey);
    }

    static String generateRandomText(int length) {

        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < length; i++) {
            sb.append(ALPHABET.charAt(random.nextInt(ALPHABET.length())));
        }

        return sb.toString();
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

    static String scramble(String text) {

        char[] data = text.toCharArray();

        swap(data, 1, 5);
        swap(data, 2, 10);
        swap(data, 7, 14);

        return new String(data);
    }

    static void swap(char[] data, int a, int b) {

        char temp = data[a];
        data[a] = data[b];
        data[b] = temp;
    }

    static String formatKey(String key) {

        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < key.length(); i++) {

            sb.append(key.charAt(i));

            if ((i + 1) % 4 == 0 && i != key.length() - 1) {
                sb.append('-');
            }
        }

        return sb.toString();
    }
}
