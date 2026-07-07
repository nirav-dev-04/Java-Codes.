package String;

public class PaliString {
    public static void main(String[] a){
        String originalStr = "Nirav";
        String reversedStr = "";

        for(int i = originalStr.length() - 1; i >= 0; i--){
            reversedStr += originalStr.charAt(i);
        }
        if(originalStr.equals(reversedStr)){
            System.out.println("The string is a palindrome.");
        } else {
            System.out.println("The string is not a palindrome.");
        }
    }
}
