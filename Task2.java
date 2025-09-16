public class Task2 {
    public static void main(String[] args) {
        String input = "Java is great and powerful";
        String[] words = input.split(" "); // split into words

        String longest = words[0]; // assume first is longest

        for (int i = 1; i < words.length; i++) {
            if (words[i].length() > longest.length()) {
                longest = words[i]; // update longest
            }
        }

        System.out.println("Longest word: " + longest);
    }
}