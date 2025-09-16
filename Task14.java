public class Task14 {
    public static void main(String[] args) {
        int[] arr = {5, 10, 15, 20, 25};

        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            if (i % 2 == 0) { // even index
                sum += arr[i];
            }
        }

        System.out.println("Sum at even indices: " + sum);
    }
}