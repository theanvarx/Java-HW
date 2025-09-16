public class Task20 {
    public static void main(String[] args) {
        String str = "apple,banana,orange";
        char separator = ',';

        String word = "";
        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) == separator) {
                System.out.println(word);
                word = "";
            } else {
                word += str.charAt(i);
            }
        }
        System.out.println(word); // last word
    }
}