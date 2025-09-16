public class Task3 {
    public static void main(String[] args) {
        String input = "Java is powerful";
        input = input.toLowerCase();

        int vowels = 0, consonants = 0;

        for (char c : input.toCharArray()) {
            if (c >= 'a' && c <= 'z') { // only letters
                if ("aeiou".indexOf(c) != -1) {
                    vowels++;
                } else {
                    consonants++;
                }
            }
        }

        System.out.println("Vowels: " + vowels);
        System.out.println("Consonants: " + consonants);
    }
}