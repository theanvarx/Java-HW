public class Task15 {
    public static void main(String[] args) {
        int[] arr = {3, 9, 1, 7, 5};

        int minIndex = 0, maxIndex = 0;

        // Find indices of min and max
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < arr[minIndex]) minIndex = i;
            if (arr[i] > arr[maxIndex]) maxIndex = i;
        }

        // Swap them
        int temp = arr[minIndex];
        arr[minIndex] = arr[maxIndex];
        arr[maxIndex] = temp;

        // Print result
        for (int num : arr) {
            System.out.print(num + " ");
        }
    }
}