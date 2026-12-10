package Strings;

public class MaxOccCharacter2 {
    public static char findMaxOccurring(String str) {
        if (str == null || str.isEmpty()) {
            return '$'; // Placeholder for empty input
        }

        int[] freq = new int[26];

        // Pass 1: Count frequencies
        for (int i = 0; i < str.length(); i++) {
            freq[str.charAt(i) - 'a']++;
        }

        int maxCount = -1;
        char maxChar = '$';

        // Pass 2: Find the character with the highest frequency
        for (int i = 0; i < str.length(); i++) {
            char current = str.charAt(i);
            if (freq[current - 'a'] > maxCount) {
                maxCount = freq[current - 'a'];
                maxChar = current;
            }
        }

        return maxChar;
    }

    public static void main(String[] args) {
        String input = "geeksforgeeks";
        System.out.println("Max occurring character: " + findMaxOccurring(input)); // Output: e
    }
}
