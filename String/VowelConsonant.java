package String;

public class VowelConsonant {
  public static void main(String a[]){
     String str = "Nirav";

     int vCount =0 , cCount =0;
    for(int i=0; i<str.length();i++){
       char ch = Character.toLowerCase(str.charAt(i));

       if(ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u'){
          vCount++;
    }
        else{
          cCount++;
        }

        System.out.println("Number of vowels: " + vCount);
        System.out.println("Number of consonants: " + cCount);
  }
}
}


  

