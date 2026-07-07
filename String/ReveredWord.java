package String;

public class ReveredWord {
  public static void main(String[] args) {
    String str= "HY MY NAME IS NIRAV";

    String[] words = str.split(" ");

    for(int i = words.length-1 ; i>=0 ;i--){
       System.out.print(words[i] + " ");
    }

  
  
}
}
