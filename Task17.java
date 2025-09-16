import java.util.*;

public class Task17 {
    public static void main(String[] args) {
        int[] arr = {1, 2, 2, 3, 4, 4, 5};

        List<Integer> result = new ArrayList<>();

        for (int num : arr) {
            if (!result.contains(num)) {
                result.add(num);
            }
        }

        System.out.println(result);
    }
}
