package String;

public class CountWords {
    public static void main(String[] args) {
        String str = "I Love Java";

        String[] words = str.split(" ");

        System.out.println("Total Words: " + words.length);
    }
}