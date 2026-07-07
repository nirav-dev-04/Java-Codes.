package String;

public class ReveredString {
    public static void main(String[] a){
        String originalStr = "Nirav";
        String reversedStr = "";

        for(int i = originalStr.length() - 1; i >= 0; i--){
            reversedStr += originalStr.charAt(i);
        }
        System.out.println("Original String: " + originalStr);
        System.out.println("Reversed String: " + reversedStr);
    }
}
