public class Task4 {
    public static void main(String[] args) {
        String input = "A man a plan a canal Panama";
        input = input.toLowerCase().replaceAll(" ", ""); // remove spaces

        boolean isPalindrome = true;
        int left = 0, right = input.length() - 1;

        while (left < right) {
            if (input.charAt(left) != input.charAt(right)) {
                isPalindrome = false;
                break;
            }
            left++;
            right--;
        }

        System.out.println("Palindrome? " + isPalindrome);
    }
}