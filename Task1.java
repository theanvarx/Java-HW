public class Task1 {
    public static void main(String[] args) {
        String input = "Java is great and Java is powerful";
        input = input.toLowerCase();   // ignore case

        String[] words = input.split(" "); // split by space

        for (int i = 0; i < words.length; i++) {
            boolean unique = true;

            // check if word already appeared before
            for (int j = 0; j < i; j++) {
                if (words[i].equals(words[j])) {
                    unique = false;
                    break;
                }
            }

            if (unique) {
                System.out.println(words[i]);
            }
        }
    }
}