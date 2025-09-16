import java.util.*;

public class Task11 {
    public static void main(String[] args) {
        String input = "aabbccc";

        // Create a map to count characters
        Map<Character, Integer> freq = new HashMap<>();

        for (char c : input.toCharArray()) {
            freq.put(c, freq.getOrDefault(c, 0) + 1);
        }

        // Print results
        for (char c : freq.keySet()) {
            System.out.println(c + ": " + freq.get(c));
        }
    }
}