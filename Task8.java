import java.util.HashSet;

public class Task8 {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 2, 4, 1, 5};
        HashSet<Integer> seen = new HashSet<>();
        HashSet<Integer> duplicates = new HashSet<>();

        for (int n : arr) {
            if (!seen.add(n)) {
                duplicates.add(n);
            }
        }

        System.out.println("Duplicates: " + duplicates);
    }
}