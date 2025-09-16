public class Task10 {
    public static void main(String[] args) {
        String input = "  Hello \t World \n ";
        String result = input.replaceAll("\\s+", "");

        System.out.println("Without spaces: " + result);
    }
}